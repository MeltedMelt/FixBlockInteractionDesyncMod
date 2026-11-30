# FixBlockInteractionDesync

Fix block interaction desync

fix from the bug that exist in Bug report

Bug link
https://bugs.mojang.com/browse/MC/issues/MC-157404 (Fixed)

https://bugs.mojang.com/browse/MC/issues/MC-275688 (Fixed)

Bug Analysis

MC-157404 : Breaking blocks that can be instantly destroyed slowly breaks the targeted block behind them
Cause : ... Sorry I forgot it... (because MC-275688... it make me forgot everything... sorry)

MC-275688 : Breaking a block and swapping hands causes a delayed break
Cause : when you swap hands right as a block finishes breaking, the client and the server disagree about which tool you used.
The client thinks you broke it with the axe.
The server thinks you used your hare hand.
(Because the swap message arrived first.)
So it decides the block isn't broken yet and makes you wait.

Why the client sends SWAP_ITEM_WITH_OFFHAND before STOP_DESTROY_BLOCK in the same tick, but it doesn't apply the swap locally, so it calculates the break with an empty hand (=12% progress, calculated far below what's needed).

Fix (tested in singleplayer)
If the swap key is pressed while block is being broken, send swap after the break check in that tick. The order becomes STOP_DESTROY_BLOCK -> SWAP_ITEM_WITH_OFFHAND, and the block break immediately.

Server-side Packet Log
t=4086 START_DESTROY_BLOCK      main=netherite_axe
t=4094 SWAP_ITEM_WITH_OFFHAND   (logged before the swap is applied)
t=4094 STOP_DESTROY_BLOCK       main=air
