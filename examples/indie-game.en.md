# One round on a two-person indie game

[简体中文](indie-game.md) · **English** · [Composable Agent Teams home](../README.en.md)

This fictional conversation and handoff illustrate how to fill in a [team record](../templates/team.en.md) and a [task sheet](../templates/work.en.md).

**User**

> Two of us are making a single-player 2D platformer. In level one you jump over obstacles, reach the exit and can retry after a fall. Alex does levels and art. Sam programs. How should we divide the work?

**Orchestrator's proposal**

Choose Games → Indie game. Game design defines retries, programming implements play, art marks the start and exit, audio creates feedback and testing checks the whole path. Alex can cover design, art and playtesting. Sam can handle programming. The source of the sounds is open. Check whether the team needs original clips.

**User's adjustment**

> I have the sounds. Drop audio production and have Sam connect the clips. Pressing retry after a fall should return the player to the start of the level. Show me the revised team first.

| Team draft v2 | Duties this round | Handoff and acceptance |
| --- | --- | --- |
| Alex · Game design | Specify spawn, fall, retry and exit rules | Sam can trace what happens after a fall using the event list |
| Alex · Art | Draw the start, exit and retry prompt | Sam can place them at agreed positions. The prompt works with sound off |
| Sam · Game programming | Implement jumping, reset and completion, and connect existing sounds | Give Alex a build that supports retry and completion |
| Alex · Testing | Try a clean run, retry after falling and retry with sound off | Give the Orchestrator steps, observations and issues |

One AI session covers orchestration and context sharing in a shared note. It tells Alex and Sam about changes and they read the latest version before taking over. The same session checks sensitive asset information as needed and records review comments separately without editing the work. The user decides acceptance.

**User confirmation and instruction**

> I confirm v2. Start with one level using the agreed retry rule.

**Orchestrator's assignments**

| Task | Owner and dependencies | Output |
| --- | --- | --- |
| T1 | Alex, independent | Event list v1. Show a prompt after falling, return to spawn on retry and clear movement speed |
| T2 | Alex, depends on T1 | Art and prompt assets |
| T3 | Sam, depends on T1, can run alongside T2 | Gameplay with temporary art and the supplied sounds |
| T4 | Sam owns integration, Alex supports, combines T2 and T3 | Playable build with finished assets |
| T5 | Alex, depends on T4 | Three playtest paths and observations |

**Direct communication**

Alex asks Sam whether a player can retry before the prompt appears. Sam suggests accepting input only when the prompt is visible. The Orchestrator confirms this fits the agreed scope. The Hub records the timing in event list v2 and notifies T2, T3 and T5. Alex adds an early keypress check.

**A revision and report**

The first playtest shows the character sliding forward after retry. The reviewer cites “clear movement speed” in the event list and returns the finding to Sam. Sam revises the reset logic. Alex rechecks the early keypress, retry and finish. The Orchestrator reports to the user.

> In the second playtest an early keypress did not skip the prompt. After retry the character stopped at spawn and could reach the exit. The prompt stayed visible with sound off. See the second T5 playtest record. Controller input is unverified. Please decide whether to accept keyboard play for this round.

The user accepts keyboard play and defers controller support. The team records the decision alongside the build.
