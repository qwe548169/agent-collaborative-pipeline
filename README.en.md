# Composable Agent Teams

## 智集 | A Specification for AI Agent Team Collaboration

Bring agent roles together and build your team your way.

[简体中文](README.md) · **English**

Composable Agent Teams is an open specification for AI team collaboration, with a collection of resources you can mix and match. Choose specialist roles, combine their skills and adapt the team’s responsibilities and size to your goal. When the project changes, the team can change with it.

Pick a project type and a team blueprint, or describe your idea in your own words and ask AI to analyze it and suggest a team. You choose the plan and decide who takes on each responsibility. Once you confirm the assignments and give the instruction to start, the Orchestrator coordinates tasks, progress, shared information, handoffs and acceptance.

[Core principles](#core-principles) · [Highlights](#highlights) · [How teams work](#how-teams-work) · [Core components](#core-components) · [Openness and compatibility](#openness-and-compatibility) · [Vision and outlook](#vision-and-outlook) · [Getting started](#getting-started)

## Core principles

**Independent roles. Independent project types. The freedom to combine them.**

Think of each professional role as a building block with reusable skills. Each project presents its own set of needs. You can borrow an existing combination or start with a goal, select the roles you need and design how their work fits together.

- **Independent roles.** Each discipline can have its own handbook covering expertise, working methods, inputs, outputs and delivery standards. Reuse a role across projects and define its duties for the work at hand.
- **Independent projects.** The project library organizes needs by type. Each type can develop its own description of requirements, workflow and acceptance criteria. New types can use existing roles immediately.
- **Flexible composition.** You decide team size, role count and assignments. Add, remove, replace, split or combine roles, or adjust a single duty.
- **Shared core roles.** The Orchestrator, Project Context Hub, Safety and Permissions Agent, and Quality Reviewer support any project. They are maintained separately from the professional role library.
- **Reusable team configurations.** Turn combinations, boundaries and handoffs that work in practice into blueprints. Other teams can adopt or adapt them.
- **Open extension.** Project types, professional roles, core roles, blueprints and collaboration rules can each evolve independently. Community contributions can benefit many projects.

## Highlights

### Combine roles with any project type

A project type describes an intended outcome. Professional roles describe reusable skills. Once you choose a project type, you can draw from the entire role library, borrow blueprints from other types or define new duties. Your team configuration sets the scope, recipients and acceptance criteria for each role in this project.

### Choose roles, executors and models separately

A role defines a responsibility. An executor is the person or agent who takes it on. One agent can cover several roles, and several agents can share a role. You can choose models and tools independently of how you assign responsibilities.

### Blueprints make handoffs explicit

A reusable blueprint explains why each role belongs, which inputs it needs, what it delivers and who receives the result. For a shared deliverable, the team names one owner, identifies each contributor’s part and agrees on what counts as done.

### Adapt the team as needs change

When goals, scale or resources change, the Orchestrator can identify gaps or overlaps in the team’s skills and propose adjustments. Each proposal explains which tasks need a handoff, which results can be reused and which need another check.

You decide whether to adopt the proposal. Record the confirmed assignments and when they take effect. Affected members hand over their work under the new agreement while other work continues.

## How teams work

**Build the team around the project’s needs.**

1. **Define the project.** Choose a type or describe your goal, requirements, constraints and expected deliverables.
2. **Get a team proposal.** AI identifies the skills involved and explains the suggested roles, their purpose and possible combinations. You can also choose the team yourself or start from scratch.
3. **Confirm assignments.** Adjust roles, executors, boundaries and handoffs. You can confirm the team and give the instruction to start in one message.
4. **Coordinate work.** Once instructed, the Orchestrator assigns tasks, tracks progress and resolves conflicts. Independent work can run in parallel. Dependent tasks wait for prerequisites. One owner integrates contributions on a joint task.
5. **Deliver and accept.** The Orchestrator reports artifacts, evidence, review findings and open work. You or a designated person decide what to accept and which work to return for revision.

Specialists can communicate directly. Decisions that affect others go into a shared record. The Project Context Hub can notify participants proactively, and participants can consult the record on demand. Teams can agree on other ways to share updates.

## Core components

| Component | Purpose and resources |
| --- | --- |
| [Projects](projects/README.en.md) | Organize work by category and subtype to help people choose a starting team |
| [Roles](roles/README.en.md) | Maintain reusable professional skills, boundaries and [role handbooks](templates/role.en.md) |
| [Core](core/README.en.md) | Provide coordination, shared context, handling of sensitive matters and quality review across projects |
| [Teams](teams/README.en.md) | Connect project types with roles through editable blueprints and suggested handoffs |
| [Protocols](protocols/README.en.md) | Define communication, assignments, dependencies, shared updates, conflict resolution, handoffs and acceptance |
| Records | Capture goals, assignments, progress, results and acceptance decisions in the [team record](templates/team.en.md) and [task and result sheet](templates/work.en.md) |

The project library currently covers **35 subtypes across six categories**, each with an editable team blueprint. The professional role library lists **25 disciplines**. You can add, update or merge project types, roles and blueprints independently.

### Four default core roles

| Core role | Default duties |
| --- | --- |
| **Orchestrator** | Acts as the sole agent in direct contact with you by default. Holds the highest scheduling authority within your mandate, interprets needs, manages members and progress, assigns work, convenes discussions, resolves conflicts and reports results |
| **Project Context Hub** | Maintains requirements, decisions, revisions, task status and artifact locations so everyone can consult the same record |
| **Safety and Permissions Agent** | Handles sensitive data and content under project rules. It can warn, request a decision or block the affected action. Routine work proceeds independently |
| **Quality Reviewer** | Reads deliverables and reports issues with consistency, completeness and conformance separately. Specialists perform tests and make corrections |

All four roles are enabled by default. You can change how they operate, combine or remove roles, or add and drop individual duties. The team record you confirm determines how your project works. Each project chooses when to adopt updates to shared handbooks and blueprints.

## Openness and compatibility

The specification is available as Markdown documents. Carry the same team configuration, shared records and handoff agreements across AI tools and sessions. Your environment determines which models, permissions, sessions and messaging options are available.

See the [contribution guide](CONTRIBUTING.en.md) to share project types, role handbooks, team blueprints, collaboration workflows, examples of using different AI tools and integrations.

## Vision and outlook

We want everyone to be able to build an AI team that fits their goals by combining roles like building blocks and reusing professional expertise across projects.

The aim is to turn professional judgment gained in real work into resources other teams can use. We would like to work with contributors in three areas.

- **Develop the handbooks.** Add judgment calls, common mistakes, examples of deliverables and reasons to return work. Extract reusable skills and consolidate overlapping duties.
- **Cover different project sizes and stages.** Describe when to combine or split roles at different stages and how to hand over existing work.
- **Improve the rules through real cases.** Identify agreements that prevented rework and information that went missing between sessions. Use redacted examples to improve the templates and protocol.

## Getting started

Give an AI assistant access to this repository or paste the [team instructions](prompts/start.en.md) and relevant templates into a conversation. Choose a blueprint directly or ask AI to suggest a team for your goal.

### Worked example · Form an indie game team

The following exchange illustrates one way to propose and adjust a team.

#### 1. Describe your goal and ask for a team

```text
Read prompts/start.en.md and help me form a team using Composable Agent Teams.
I want to make a single-player 2D platformer. Start with one playable level.
Players should be able to jump over obstacles, reach the exit and retry after falling.
I will set the direction and decide what to accept.
Suggest professional and core roles. Explain which duties one agent could combine,
who receives each deliverable and how to check it. Show a draft first and wait for me.
```

#### 2. Adjust the proposal

> I have the sound clips. Have the programming agent connect them and drop audio production. Retrying after a fall should put the character at the start with zero velocity. Update the team proposal and show the order of handoffs.

#### 3. Confirm the team and direct the Orchestrator

> I confirm this team. Start now. Record the assignments, identify parallel tasks and prerequisites, and name one owner for each deliverable. Tell me where to find the build, what you verified and which decisions need my input.

When using separate sessions, give each executor the [team record](templates/team.en.md), latest decisions and relevant [task sheet](templates/work.en.md). The [indie game example](examples/indie-game.en.md) shows how to record an assignment, a requested change, a revision and an acceptance decision.

[Explore the project design](docs/overview.en.md) · [Browse team blueprints](teams/README.en.md) · [Contribute](CONTRIBUTING.en.md)

**Composable Agent Teams — Compose Your Agents, Build Your Team.**

## Contact

Project contact　邵阳 (Shaoyang)

[s761313172@gmail.com](mailto:s761313172@gmail.com)
