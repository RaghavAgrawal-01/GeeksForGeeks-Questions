class Solution
{
    public ArrayList<ArrayList<Integer>> findCorners(double l, double[][] points)
    {
        double px = points[0][0];
        double py = points[0][1];
        double qx = points[1][0];
        double qy = points[1][1];

        double dx = qx - px;
        double dy = qy - py;
        double dist = Math.hypot(dx, dy);

        double ux = -dy / dist;
        double uy = dx / dist;
        double half = l / 2.0;

        double[][] raw = new double[][]
        {
            {px + ux * half, py + uy * half},
            {px - ux * half, py - uy * half},
            {qx + ux * half, qy + uy * half},
            {qx - ux * half, qy - uy * half}
        };

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(4);
        for(double[] pt : raw)
        {
            ArrayList<Integer> pair = new ArrayList<>(2);
            pair.add((int) Math.floor(pt[0] + 1e-9));
            pair.add((int) Math.floor(pt[1] + 1e-9));
            ans.add(pair);
        }

        ans.sort((a, b) ->
        {
            int cmp = Integer.compare(a.get(0), b.get(0));
            return (cmp != 0) ? cmp : Integer.compare(a.get(1), b.get(1));
        });

        return ans;
    }
}