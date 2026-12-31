# Releasing Asterisk-Java

Releases of the 3.x line are published to [Maven Central](https://central.sonatype.com/)
from GitHub Actions using the `Release` workflow.

## Prerequisites

The repository must have these Actions secrets configured:

| Secret | Purpose |
| --- | --- |
| `CENTRAL_USERNAME` | Username of a Central Portal user token for a member of the `org.asteriskjava` namespace |
| `CENTRAL_PASSWORD` | Password of the same Central Portal user token |
| `GPG_PRIVATE_KEY` | Private key used to sign Maven Central artifacts (key `EA919AF2`) |
| `GPG_PASSPHRASE` | Passphrase for `GPG_PRIVATE_KEY` |

Generate Central Portal user tokens at
<https://central.sonatype.com/account>. Tokens are valid for 12 months and
must be rotated before they expire. When rotating, update
`CENTRAL_USERNAME` and `CENTRAL_PASSWORD` in the repository secrets.

The old `NEXUS_USERNAME` and `NEXUS_PASSWORD` secrets are obsolete and are no
longer used.

## Release steps

1. Make sure `main` builds and is on a `-SNAPSHOT` version in `pom.xml`.
2. Go to **Actions → Release → Run workflow** on `main`.
3. Enter:
   - **version**: the version to release, for example `3.43.0`
   - **next_version**: the next development version on `main`, for example `3.44.0-SNAPSHOT`
4. The workflow:
   - updates the Maven and Gradle version examples in `README.md` to the release version
   - runs `maven-release-plugin` (`release:prepare` and `release:perform`) with the `deploy` profile
   - deploys and publishes the artifact through the Central Portal using `central-publishing-maven-plugin` (`autoPublish` and `waitUntil=published`)
   - pushes the release tag (for example `3.43.0`) only after the Central publication succeeds
   - opens a pull request back to `main` that keeps `pom.xml` on `next_version` and leaves `README.md` showing the released version
5. Review and merge the post-release pull request when CI is green.

If the Central publication fails, the release tag is not pushed. Check the
Central Portal deployments page for any failed deployment before retrying
with a correction or a new version.

Maven Central rejects already-published coordinates, so never reuse a version
that was successfully published.

## Notes

- `main` stays on a `-SNAPSHOT` version between releases.
- The release workflow is deliberately manual so a release is only started
  by someone with write access to the repository.
- The `4.x` line currently has its own publishing setup; this document covers
  the `main` (3.x) workflow.
