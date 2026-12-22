# Backend development · `backend`

[简体中文](backend.md) · **English** · [Composable Agent Teams home](../README.en.md)

**Purpose**　Turn business rules into behavior other participants can use. Describe how inputs change state, when operations are rejected and how to recover after an interruption.

**Skills to combine**　Domain modeling, interface design, storage, consistency, access decisions, concurrency and troubleshooting. Select the skills this delivery needs.

**Before starting**　Get one success case and one failure example from the requester. Agree with the caller on inputs, results, failure meanings and retries. Identify who owns the data, who presents results and who confirms the rules.

| Setting | Duties and boundaries | Recipient and acceptance example |
| --- | --- | --- |
| Web · SaaS dashboard | Create team invitations and handle duplicate submissions. Product supplies the email copy | Give the frontend the invitation status. Repeated clicks leave one valid invitation |
| Games · Indie game | Save progress and detect conflicting versions across devices. The designer defines checkpoints | Give the game programmer a save and load contract. Uploading an older save preserves the newer one and signals a conflict |
| Film · Asset platform | Track footage and version relationships. The editor chooses the cut | Give the editor a version list. An older edit still resolves to the original footage after a source update |

**Delivery**　Provide the agreed behavior, implementation or design, success and failure examples, and known limits. When shared behavior changes, explain the difference and affected callers, then update the decision under the [protocol](../protocols/README.en.md).

**Extension**　When two roles share this handbook, specify which data, actions and recipients each owns. Choose languages, tools and models within the project.
