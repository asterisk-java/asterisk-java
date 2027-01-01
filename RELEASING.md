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
https://central.sonatype.com/usertoken. Tokens are valid for 12 months and
must be rotated before they expire. When rotating, update
`CENTRAL_USERNAME` and `CENTRAL_PASSWORD` in the repository secrets.

The old `NEXUS_USERNAME`, `NEXUS_PASSWORD`, and `GPG_KEY_ID` secrets are
obsolete and are no longer used.

## Release steps

1. Make sure `main` builds and is on a `-SNAPSHOT` version in `pom.xml`.
2. Go to **Actions → Release → Run workflow** on `main`.
3. Enter:
   - **version**: the version to release, for example `3.43.0`
   - **next_version**: the next development version on `main`, for example `3.44.0-SNAPSHOT`
4. The workflow:
   - updates the Maven and Gradle version examples in `README.md` to the release version
   - runs `maven-release-plugin` (`release:prepare` and `release:perform`) with the `deploy` profile
   - pushes the `post-release/<version>` recovery branch before publishing, without pushing the release tag
   - deploys and publishes the artifact through the Central Portal using `central-publishing-maven-plugin` (`autoPublish` and `waitUntil=published`)
   - pushes the release tag (for example `3.43.0`) only after the Central publication succeeds
   - opens a pull request back to `main` that keeps `pom.xml` on `next_version`, leaves `README.md` showing the released version, and carries the labels `kind/documentation` and `meta/skip-changelog`
5. Publish the GitHub Release manually from the Release Drafter draft:
   - open the repository's **Releases** page and edit the draft created by Release Drafter
   - set the tag to the pushed release tag (for example `3.43.0`) and publish the release

   The release workflow no longer triggers on a published GitHub Release; publishing the draft is a separate manual step after the tag exists.
6. Review and merge the post-release pull request. Use a merge commit or rebase, not a squash merge, so the tagged release commit remains in `main`'s history. The pull request is created with `GITHUB_TOKEN`, so CI does not run automatically; close and reopen the pull request to trigger CI, or verify the changes locally before merging.

## Dry run

To test the release setup without publishing anything, run the workflow with
**dry_run** enabled. Use the version you intend to release next.

A dry run builds and signs the release exactly like a real run and uploads it
to the Central Portal, where it is validated (token, namespace permission,
signatures, POM metadata). It is not published, and no tag, branch or pull
request is pushed.

Afterwards drop the validated deployment on the Central Portal
[deployments page](https://central.sonatype.com/publishing/deployments). Do
not press **Publish** there: that would release the version without a tag.

## Recovery after a failed release run

The workflow pushes `post-release/<version>` before publishing starts. That
branch contains the README update commit, the release commit
(`[maven-release-plugin] prepare release <version>`), and the next-development
commit. The tag `<version>` is pushed only after the Central publication
succeeds. Pushing the branch early preserves those commits if the runner fails
during or after `release:perform`.

If the workflow fails after `post-release/<version>` has been pushed:

1. Check the Central Portal deployments page for `<version>` and wait until the deployment reaches a final state (published or failed).
2. If the deployment failed, was aborted, or was never published:
   - delete the stale recovery branch:
     ```bash
     git push origin --delete post-release/<version>
     ```
   - clean up any failed or aborted deployment in the Central Portal
   - fix the cause and rerun the workflow

   Do not reuse a version that Central already published.
3. If `<version>` is published to Central but the release tag is missing:
   - fetch the recovery branch and tag its release commit:
     ```bash
     git fetch origin "refs/heads/post-release/<version>:refs/remotes/origin/post-release/<version>"
     release_commit="$(git log --format=%H -1 --grep='\[maven-release-plugin\] prepare release <version>' origin/post-release/<version>)"
     test -n "$release_commit"
     git tag -a <version> "$release_commit" -m "Release <version>"
     git push origin <version>
     ```
   - open the follow-up pull request manually from the recovery branch:
     ```bash
     gh pr create --repo asterisk-java/asterisk-java \
       --base main --head post-release/<version> \
       --title "Prepare next development version after <version>" \
       --label kind/documentation --label meta/skip-changelog \
       --body "Automated post-release changes for <version>. Merge with a merge commit or rebase, not squash."
     ```
4. If the release tag exists but the follow-up pull request is missing, open the pull request manually from `post-release/<version>` as described above, then continue with the normal post-release steps (GitHub Release and pull request merge).

If the workflow fails during or before `release:prepare`, nothing has been
pushed and the workflow can be retried after fixing the cause.

## Notes

- `main` stays on a `-SNAPSHOT` version between releases.
- Maven Central rejects already-published coordinates, so never reuse a version that was successfully published.
- The release workflow is deliberately manual so a release is only started by someone with write access to the repository.
- The `4.x` line currently has its own publishing setup; this document covers the `main` (3.x) workflow.
