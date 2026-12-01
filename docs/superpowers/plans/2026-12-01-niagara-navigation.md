# Aura beta116 · Niagara navigation implementation

User approved proposals 1, 2, 3, 4 and 7. Base latest Sony beta115 5a7637e and choreography branch 3f88695, integrated using a normal merge in an isolated worktree. Original workspace WIP is preserved.

1. HomeScreen separates favorite and catalogue lazy lists, preserves independent positions, restores favorites on Back/HOME, and keeps search cursor/IME local. Catalogue indexes include only its heading and alphabet groups.
2. HeaderSettings persists home_position_percent 0..40. HomeSizing controls update on release. HomeScreen reserves two row heights from measured list capacity before applying the offset.
3. AlphabetRail remains on the normal side. NiagaraAlphabetEdge observes a narrow opposite-side strip within list bounds, locks vertical motion after slop and maps continuous finger position to letters. Horizontal system gestures retain ownership.
4. AppPopups retains single-tap launch and long-press actions, adds horizontal start-to-end swipe and accessible action, real Android shortcuts, related app associations (up to six) and existing widget add callback. The shared dialog is centered. Related associations are backed up through validated BackupExtras.
5. Bottom button supports tap/search/panel/app and an upward swipe secondary action. Long press opens its editor. Restoring a backup reloads the current configuration with a preferences listener.

Delegation used separate file ownership for settings, popup implementation and button/backup. Coordinator implements navigation and integration, source review, assembleBeta/lintBeta and GitHub release records. No automatic suites or permission changes. Physical motion review remains a separate gate.

animated-sprites installed using the requested npx package command with global Codex targeting. Its review principles distinguish anchored action/timing from runtime verification. Actual sprite generation is outside these approved navigation features.
