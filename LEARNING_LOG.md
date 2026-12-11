## Day 3 — Phase 0: IntelliJ + First Maven Project
- Installed IntelliJ IDEA Community Edition.
- Set up `pom.xml` and Maven standard folder structure: `src/main/java/com/aman/taskmanager/...`
- Created `Task.java` (basic model — will expand in Phase 1).
- Created `Main.java` — prints tasks + completion status.
- Ran `Main.java` in IntelliJ — output verified.
- Pushed project to GitHub. Verified: `pom.xml` and `src/` visible; `.idea/` excluded.

**English recording:** `day-03-intellij.m4a` (90 sec explaining IntelliJ + Maven + first class).

**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New words:**
- IDE, IntelliJ IDEA, pom.xml, groupId, artifactId, Maven folder structure, source root, test root, package

**Next:** Module 0.4 — Basic Git workflows (branches, pull requests) + Phase 0 final review.


## Day 4 — Phase 0: Branches & Pull Requests

- Learned branch concepts: independent lines of commits, merged via PR.
- Created feature branch: `feature/add-priority-enum`.
- Added `Priority` enum (LOW, MEDIUM, HIGH) — pure Java, no dependencies.
- Updated `Task` to include `priority` field with backward-compatible constructors.
- Ran `Main.main()` in IntelliJ — output confirmed priority appears in `toString`.
- Pushed branch: `git push -u origin feature/add-priority-enum`.
- Opened PR #1: "feat: add Priority enum and attach to Task".
- Self-reviewed the diff and left one comment.
- Merged via **Squash and merge** (one clean commit on `main`).
- Deleted remote branch (GitHub) + local branch (`git branch -d`).
- Pulled main locally → confirmed merge.

**English recording:** `day-04-branches.m4a` (90 sec explaining branch + PR workflow).
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New words:**
- branch, checkout, feature branch, pull request, diff, merge, squash, review, base branch, compare branch, merge commit

**Next:** Phase 0 wrap-up + Phase 1 (Core Java deep dive).
