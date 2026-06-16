public class MiningShip extends SpaceVessel{
    float[][] cargoHold;
    MiningShip(short shipId,
               boolean operationalStatus,
               char fleetClassification,
               float[][] cargoHold)
    {
        super(shipId, operationalStatus, fleetClassification);
        this.cargoHold = cargoHold;
    }
    public float calculateTotalOreWeight()
    {
        float total = 0;

        for(int i = 0; i < cargoHold.length; i++)
        {
            for(int j = 0; j < cargoHold[i].length; j++)
            {
                total += cargoHold[i][j];
            }
        }

        return total;
    }
    public float findHeaviestContainer()
    {
        float max = cargoHold[0][0];

        for(int i = 0; i < cargoHold.length; i++)
        {
            for(int j = 0; j < cargoHold[i].length; j++)
            {
                if(cargoHold[i][j] > max)
                {
                    max = cargoHold[i][j];
                }
            }
        }

        return max;
    }
}