package board;

public sealed interface ShotResult {
    record Miss() implements ShotResult{}
    record Hit() implements ShotResult{}
    record Sunk(ShipType ship) implements ShotResult{}
    record AlreadyCalled() implements ShotResult{}
}