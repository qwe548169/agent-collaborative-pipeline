# About Composable Agent Teams

[简体中文](overview.md) · **English** · [Composable Agent Teams home](../README.en.md)

Composable Agent Teams keeps team formation, role definitions and collaboration rules independent. Users select roles for their goals and decide how large the team should be, who does what and how everyone works together.

| System | Question | What it covers |
| --- | --- | --- |
| Team System | Who should participate in this delivery? | [Project types](../projects/README.en.md), [team blueprints](../teams/README.en.md), AI proposals and the user's confirmed assignments |
| Role System | What can each participant do and deliver? | [Core roles](../core/README.en.md), [professional roles](../roles/README.en.md), reusable skills and project duties |
| Collaboration Protocol | How do they work together? | [Instructions, dependencies, shared decisions, handoffs, review and acceptance](../protocols/README.en.md) |

## From shared libraries to your team

The project library describes products you might deliver. The professional role library describes skills you can reuse. Blueprints connect the two by suggesting responsibilities and handoffs. One type can have several blueprints. You can adapt a blueprint to another type or start a new type with a blank team.

Start with the skills your goal calls for and combine them into project responsibilities. Assign people and agents yourself or ask AI to suggest a team. The user confirms the final arrangements.

| Concept | Meaning |
| --- | --- |
| Profession | An area of expertise that can apply across projects |
| Capability | Knowledge, skills and judgment needed for the work |
| Project role | A set of duties, boundaries, recipients and acceptance criteria for the current project |
| Executor | A person or Agent instance doing the work. Executors can share or combine roles |
| Model | A model the Agent uses for a task, selected or changed independently |
| Team blueprint | A suggested combination designed around an outcome |
| Project team | The duties, executors, authority and handoffs the user has confirmed for this round |

Keep a [team record](../templates/team.en.md) when the user confirms the assignments. The library can evolve while a project follows its agreed duties. The user decides when to adopt an update or change the division of work.

## How the team handles changes

When goals, responsibilities or acceptance criteria change, the Orchestrator identifies the affected tasks, dependencies and handoffs. The user decides on changes to agreed scope. The Project Context Hub records the decision, version and effective time and shares them with the people and agents involved.

The team keeps accepted outputs and earlier records. Schedule revisions and checks for affected work while other tasks continue.

[See a worked example](../examples/indie-game.en.md) · [Give the team instructions to AI](../prompts/start.en.md)
