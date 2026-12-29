# Echoes of the End (Bedrock Edition)

This is the Bedrock conversion of the Java mod concept. Bedrock add-ons cannot currently register arbitrary new End biome IDs through the supported add-on interfaces. This pack therefore recreates five regional identities on existing End terrain while preserving the central dragon arena.

## Import
Import the generated `.mcaddon` into Minecraft Bedrock, then enable both the Behavior Pack and Resource Pack in a world. The script API dependency requires a Bedrock version that supports `@minecraft/server` 2.0.0.

## Current implementation scope
- Five directional End regions with themed surface decoration.
- Void Crystal block and item.
- Aster Knight and Prisma Matriarch summonable custom entities.
- End-region decoration generated around players.

This is an in-progress conversion; structure generation, full custom models/textures, additional blocks/items, spawn balancing, and in-game compatibility testing remain to be completed.
