# Beacon Range

Beacons reach further. You choose how much further via command or in the config file. That's it.

## Commands

`/beaconrange` shows the current multiplier and max range

`/beaconrange set <multiplier>` changes it and saves the config (operators only)

`/beaconrange reload` re-reads `config/beaconrange.json` after editing it by hand (operators only)

## Details

Look at the vanilla range: https://minecraft.wiki/w/Beacon#Range. The value you enter into the command or the config is the multiplier. For example, if you set the multiplier to 3.0, your max range beacon will have a range of 150 blocks now. Fractions work, for example 1.5.

The configuration file (`config/beaconrange.json`) is created the first time you launch the game.

## Requirements

This mod depends on the Fabric API for command support. The version should probably not matter according to my testing. 
