public class Solution{
     public static void main(String[] args)
    {
        float[][] cargo1 =
                {
                        {1000.5f, 2000.0f},
                        {1500.0f, 3000.25f}
                };

        float[][] cargo2 =
                {
                        {5000.0f, 6000.0f},
                        {7000.0f, 8000.0f}
                };

        SpaceVessel[] fleet = new SpaceVessel[2];
        fleet[0] = new MiningShip(
                (short)1001,
                true,
                'A',
                cargo1);

        fleet[1] = new MiningShip(
                (short)1002,
                false,
                'B',
                cargo2);

        MiningShip ship = (MiningShip) fleet[0];

        System.out.println(
                "Total Ore Weight = "
                        + ship.calculateTotalOreWeight());

        System.out.println(
                "Heaviest Container = "
                        + ship.findHeaviestContainer());
    }
}