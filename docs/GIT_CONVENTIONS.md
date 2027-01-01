# Writing commits, branches and pull requests

The branch workflow and merge methods are in [GIT_WORKFLOW.md](GIT_WORKFLOW.md). This file covers **how to write them**.

## General rules
- Write branch names, commits, pull requests, tags and release notes **in English**. The same applies to code, comments and documentation, see [CODE_STYLE.md](CODE_STYLE.md).
- **Do not credit AI as an author.** Do not add `Co-Authored-By: Claude`, `Generated with Claude Code` or similar lines to commits or pull requests.
- The commit author is the **OzuSus** GitHub account. Other contributors use their own account.

## Branch names
`<type>/<short-description>`: lower case, words joined with hyphens.

| Good | Bad |
|---|---|
| `feature/piece-snapping` | `feature/new` |
| `fix/zoom-crash-on-rotate` | `fix/bug1` |

Branch types are listed in [GIT_WORKFLOW.md](GIT_WORKFLOW.md#branches).

## Commits
```
<type>: <summary>

<body: what changed and why, when the summary is not enough>
```
- `type`: `feat`, `fix`, `docs`, `test`, `refactor`, `perf`, `build`, `ci`, `chore`.
- Start the summary with a verb in the imperative (`add`, `fix`, not `added`). Use at most 72 characters and no final full stop.
- One meaningful change per commit. Avoid `update`, `fix bug` and `wip`.

Example:
```
feat: snap pieces to their neighbours

Pieces released within 12dp of a matching edge now lock together,
so players do not need pixel-perfect placement on small screens.
```

## Pull requests
The title uses the same format as a commit, because it becomes the commit title after a squash.

The description must be **detailed** enough for someone who has not seen the code. Fill in every section of the [template](../.github/pull_request_template.md):

| Section | What to write |
|---|---|
| Summary | What the pull request does, in 1-3 sentences |
| Why | The problem or need behind the change |
| Changes | Each key change, grouped by module or file |
| Testing | Commands run with their results, devices tried |
| Screenshots | Before and after for UI changes, otherwise `N/A` |
| Risks and limitations | Risks, work left out, anything not verified |

List only tests that were actually run. Write `N/A` for sections that do not apply instead of deleting them.
