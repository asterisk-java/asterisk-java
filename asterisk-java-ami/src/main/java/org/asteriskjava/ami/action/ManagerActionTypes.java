/*
 * Copyright 2004-2026 Asterisk Java contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.asteriskjava.ami.action;

import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/**
 * Response classes of AMI actions: the class an action class gives to the type parameter {@code R} of
 * {@link ManagerAction}, directly or through its superclasses, e.g. {@code CommandActionResponse} for
 * {@code CommandAction extends AbstractManagerAction<CommandActionResponse>}.
 * <p>
 * The response class of an action class is resolved once and kept.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class ManagerActionTypes {
    private static final TypeVariable<?> RESPONSE_PARAMETER = ManagerAction.class.getTypeParameters()[0];
    private static final ClassValue<Class<? extends ManagerActionResponse>> RESPONSE_TYPES = new ClassValue<>() {
        @Override
        protected Class<? extends ManagerActionResponse> computeValue(Class<?> actionClass) {
            return resolveResponseType(actionClass);
        }
    };

    private ManagerActionTypes() {
    }

    /**
     * The response class of the given action class.
     *
     * @throws IllegalArgumentException when the class is not a {@link ManagerAction}, or does not give {@code R} a
     *                                  class, e.g. it extends the raw {@code AbstractManagerAction} or has a type
     *                                  parameter of its own for the response
     */
    public static Class<? extends ManagerActionResponse> responseType(Class<?> actionClass) {
        return RESPONSE_TYPES.get(actionClass);
    }

    private static Class<? extends ManagerActionResponse> resolveResponseType(Class<?> actionClass) {
        if (!ManagerAction.class.isAssignableFrom(actionClass)) {
            throw new IllegalArgumentException("%s is not a ManagerAction".formatted(actionClass.getName()));
        }
        Type responseType = responseArgument(actionClass);
        if (responseType instanceof ParameterizedType parameterized) {
            responseType = parameterized.getRawType();
        }
        if (responseType instanceof Class<?> responseClass
                && ManagerActionResponse.class.isAssignableFrom(responseClass)) {
            return responseClass.asSubclass(ManagerActionResponse.class);
        }
        throw new IllegalArgumentException("""
                %s does not give the response type R of ManagerAction a class, e.g. extends \
                AbstractManagerAction<DefaultActionResponse>""".formatted(actionClass.getName()));
    }

    /**
     * The type argument of {@code R} as seen from {@code type}: a class or a parameterized type when it is bound, a
     * type variable when it is not (a raw supertype, or a type parameter of the class of {@code type} that
     * {@code type} does not bind), {@code null} when {@code type} is not a {@link ManagerAction}.
     */
    private static @Nullable Type responseArgument(@Nullable Type type) {
        Class<?> rawClass = rawClass(type);
        if (rawClass == null || !ManagerAction.class.isAssignableFrom(rawClass)) {
            return null;
        }
        Type argument;
        if (rawClass == ManagerAction.class) {
            argument = RESPONSE_PARAMETER;
        } else {
            argument = responseArgument(rawClass.getGenericSuperclass());
            for (Type superinterface : rawClass.getGenericInterfaces()) {
                if (argument == null) {
                    argument = responseArgument(superinterface);
                }
            }
        }
        if (argument instanceof TypeVariable<?> variable && type instanceof ParameterizedType parameterized) {
            TypeVariable<?>[] parameters = rawClass.getTypeParameters();
            for (int i = 0; i < parameters.length; i++) {
                if (parameters[i].equals(variable)) {
                    return parameterized.getActualTypeArguments()[i];
                }
            }
        }
        return argument;
    }

    private static @Nullable Class<?> rawClass(@Nullable Type type) {
        if (type instanceof Class<?> typeClass) {
            return typeClass;
        }
        if (type instanceof ParameterizedType parameterized && parameterized.getRawType() instanceof Class<?> raw) {
            return raw;
        }
        return null;
    }
}
