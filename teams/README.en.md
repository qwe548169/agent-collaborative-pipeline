# Team blueprints

[简体中文](README.md) · **English** · [Composable Agent Teams home](../README.en.md)

Each row suggests an editable division of work. Use the category and subtype IDs in the [project library](../projects/README.en.md), such as `web/saas`. Names refer to the [professional role library](../roles/README.en.md). Configure [core roles](../core/README.en.md) separately.

Check the handoff against this round's goal. Adapt any type's blueprint, add, remove, replace, combine or split roles, change how many people share each role or start with a [blank team](../templates/team.en.md). For AI suggestions, use the [team instructions](../prompts/start.en.md). You decide team size and can rename a blueprint.

## Web · `web`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Official site · `site` | Content planning, UI design, Frontend development | Content supplies copy, UI specifies hierarchy and frontend delivers navigable pages |
| SaaS dashboard · `saas` | Product, Frontend development, Backend development, Testing, UI design | Product sets invite rules, UI maps states, frontend and backend agree on responses, testing checks repeat invites |
| Online tool · `utility` | Product, UI design, Frontend development, Testing | Product supplies input and output examples, frontend implements the design and testing checks edge cases |
| Community · `community` | Product, Content planning, Frontend development, Backend development, Testing | Content defines posting rules, developers implement visibility and testing checks each audience |
| Online store · `commerce` | Product, UI design, Frontend development, Backend development, Testing | Product defines order states, developers align stock feedback and testing checks checkout and cancellation |

## Mini programs · `mini`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Utility · `utility` | Product, Frontend development, Backend development, UI design | Product selects a common task, UI maps the interaction and developers deliver the full flow |
| Shopping · `commerce` | Product, Frontend development, Backend development, Testing | Product maps orders, developers agree on payment callbacks and testing checks interrupted flows |
| Content · `content` | Content planning, UI design, Frontend development, Backend development | Content supplies sections and a sample, developers build the feed and reader from the layout |
| Social · `social` | Product, UI design, Frontend development, Backend development, Testing | Product defines invitations, developers connect sharing to joining and testing checks expired links |
| Game · `game` | Game design, Game programming, Art, Testing | Design defines a round, programming integrates art and testing checks resume after backgrounding |
| Local services · `local` | Product, UI design, Frontend development, Backend development, Testing | Product defines time slots, developers implement booking and testing simulates competing bookings |

## Apps · `app`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Utility · `utility` | Product, Mobile development, UI design, Testing | UI supplies offline states, mobile implements local actions and testing checks data after restart |
| Social · `social` | Product, Mobile development, Backend development, UI design, Testing | Backend and mobile agree on message states and testing checks retries after disconnection |
| Content · `content` | Content planning, Mobile development, Backend development, UI design | Content supplies a sample, backend provides the catalog and mobile restores the reading position |
| Health · `health` | Product, Domain specialist, Mobile development, UI design, Testing | A specialist checks meanings, mobile builds data entry and testing checks units and dates |
| Shopping · `commerce` | Product, Mobile development, Backend development, UI design, Testing | Product sets cart rules, backend and mobile sync quantities and testing checks across devices |
| Education · `education` | Content planning, Domain specialist, Mobile development, Backend development, Testing | A specialist reviews exercises, mobile submits answers and backend saves progress for testing |

## Games · `games`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Indie game · `indie` | Game design, Game programming, Art, Audio, Testing | Design supplies events, programming connects visuals and audio, and testing records completion and retry |
| Mobile game · `mobile` | Game design, Game programming, Art, Audio, Testing | Design sets touch targets, art and programming adapt screens and testing checks feedback across devices |
| Browser game · `web` | Game design, Game programming, Art, Frontend development, Testing | Programming delivers play, frontend embeds it, art supplies assets and testing checks loading and input |
| Mini program game · `mini` | Game design, Game programming, Art, Backend development, Testing | Design defines scoring, programming and backend connect the leaderboard and testing checks repeat submissions |
| Game utility · `tools` | Tool development, Game programming, Art, Testing | An artist supplies assets, a tool developer converts them and the programmer and tester check the import |
| Game editor · `editor` | Game design, Tool development, UI design, Game programming, Testing | A designer supplies a level, a tool developer builds the editor and a programmer loads the export for a playtest |

## Film and video · `film`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Short film · `short` | Directing, Screenwriting, Cinematography, Editing, Color grading, Production | Writing delivers a script, directing and camera plan shots, color follows picture lock and production receives the cut |
| Series · `series` | Production, Screenwriting, Directing, Cinematography, Editing, Color grading | Writing outlines episodes, directing and camera shoot each one, editing and color check continuity |
| Documentary · `documentary` | Research, Directing, Cinematography, Editing, Audio, Production | Research supplies sources and questions, camera records, editing checks quotes and audio cleans dialogue |
| Commercial · `ad` | Production, Screenwriting, Directing, Cinematography, Editing, Audio | Writing distills the message, directing and camera deliver shots, editing and audio meet the time limit |
| Short video · `video` | Content planning, Cinematography, Editing | Content hands off a storyboard, camera captures vertical footage and editing exports for the channel |
| Animation · `animation` | Directing, Screenwriting, Art, Animation, Audio, Editing | Art supplies designs, animation follows the storyboard and audio and editing align cues |
| Production tool · `tools` | Editing, Tool development, UI design, Testing | An editor describes the workflow, a tool developer implements the agreed UI and a tester checks exports |
| Asset platform · `assets` | Production, Editing, Frontend development, Backend development, UI design, Testing | Production and editing define searches, developers deliver version lookup and testing traces old assets |

## General · `general`

| Type | Suggested roles | First handoff |
| --- | --- | --- |
| Internal tool · `internal` | Product, Frontend development, Backend development, Testing | Product maps approvals, developers align states and testing checks returns and resubmissions |
| AI application · `ai` | Product, AI engineering, Frontend development, Backend development, Testing | Product supplies inputs, AI engineering provides outputs, developers integrate and testing checks failure messages |
| Data platform · `data` | Data engineering, Data analysis, Backend development, Frontend development, Testing | Analysis defines metrics, data engineering supplies samples, developers display results and testing recomputes them |
| IoT companion · `iot` | Device integration, Backend development, Mobile development, Testing | Device integration supplies messages, backend and mobile sync state and testing checks reconnection |

## Adapt a blueprint

An indie game's programmer can handle local saves. When players need progress across devices, the team might add a backend developer and agree on conflict handling with the programmer. As the project grows, split gameplay and saves between two programmers with separate ownership. Once the user confirms, these choices apply to that project.

Several blueprints can share a type. For instance, `games/indie` could have a playable level blueprint and a cloud saves blueprint, each with its own goal, handoff and acceptance example.
