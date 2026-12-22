# Collaboration protocol

[简体中文](README.md) · **English** · [Composable Agent Teams home](../README.en.md)

**The user chooses the goal and the team. Once instructed to begin, the Orchestrator coordinates delivery under the confirmed assignments.** The steps below use the default [core roles](../core/README.en.md). Follow the [team record](../templates/team.en.md) when the user changes duties. Leave removed steps out of the workflow.

## 1. Reach agreement

1. **Choose a project.** The user can select a type or describe the intended outcome, situation and constraints. AI summarizes its understanding and identifies unknowns that affect staffing.
2. **Choose a team.** The user can name participants, adapt a blueprint or request a proposal. A proposal identifies each professional role, rationale, duties, executor, output and recipient. Show core roles separately. Suggest ways to cover gaps by combining roles, adding skills or adjusting scope.
3. **Confirm assignments.** Record the version, responsibilities and decision the user accepts. Discuss proposals while they are drafts. Wait for an instruction to start. The user can confirm and start in the same message.
4. **Direct the work.** The Orchestrator translates the instruction into an observable result, identifies what goes first, assigns ownership and defines acceptance. Refer decisions beyond its mandate to the user.

## 2. Assign and collaborate

Use the [task and result template](../templates/work.en.md) to identify the goal, owner, contributors, input versions, permitted changes, recipient and acceptance criteria. A message can cover a small task.

| Type | When work can start | Who delivers |
| --- | --- | --- |
| Independent | Inputs are ready and concurrent changes do not overlap | Each task owner |
| Dependent | Required upstream work meets the agreed conditions | The owner who uses that work |
| Collaborative | Contributors can start when their inputs are ready. Check required outputs before integration | One owner integrates, each contributor delivers their part |

Participants may communicate directly, ask questions and share materials. Agree on ownership or editing order for shared work. When tasks depend on each other, the Orchestrator identifies a smaller decision that can come first. For example, settle event names before programming and audio work independently. For a persistent disagreement, bring the affected people together and explain options and consequences.

## 3. Share context

Choose a current record everyone involved can consult, such as a project document or shared conversation. The Context Hub maintains the goal, team revision, decisions, contracts, progress, blockers and artifact locations. The Orchestrator can summarize progress in one line while executors read the details they need. Both refer to the same decision.

- **Proactive updates.** Tell affected participants what changed, when it takes effect and which outputs need another look.
- **On-demand reading.** Check the current version when taking over, resuming and submitting work. Teams can choose other timing and channels.
- **Shared agreements.** Roles relying on the same interface, asset or event agree on format, meaning, examples and version. Record consequential conclusions from direct conversations. Keep changes to confirmed scope as proposals until approved.

When sources disagree, pause the affected part and record conflicting versions and consequences. The Orchestrator resolves issues within its authority and asks the user when needed. After the Hub updates the record, notify affected people which version to resume from. Other work can continue.

## 4. Submit, review and accept

Executors provide artifacts, observed results, evidence and unverified items. When blocked, report completed work, missing conditions and how to resume. The reviewer checks against the agreement and records comments separately. For behavior spanning several outputs, a designated executor checks the integrated result and reports observations.

The Orchestrator distinguishes submitted, revision requested and accepted work. Report usable results, evidence, risks and decisions to the user. The user or a delegated acceptor decides what to accept. Identify checks that were skipped.

For revisions, specify the unmet condition and how to recheck it. Keep the prior record. Before a change of owner, hand over the latest work and stop previous edits in that area. Keep late submissions as history. Schedule corrections and downstream checks for affected work only.

## 5. Let the team evolve

When needs change, the Orchestrator explains missing skills, possible combined duties, proposed additions or removals, and the impact on tasks and timing. Once the user confirms, update the team revision, effective time and handoff. Duties the user cancels can end entirely. Each project decides when to adopt library or blueprint updates.
