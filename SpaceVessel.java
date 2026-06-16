public abstract class SpaceVessel
{
    short shipId;
    boolean operationalStatus;
    char fleetClassification;
    SpaceVessel(short shipId,
                boolean operationalStatus,
                char fleetClassification)
    {
        this.shipId = shipId;
        this.operationalStatus = operationalStatus;
        this.fleetClassification = fleetClassification;
    }
}