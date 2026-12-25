class Solution
{
    private double dist(double[] a, double[] b)
    {
        double dx = a[0] - b[0];
        double dy = a[1] - b[1];
        return Math.hypot(dx, dy);
    }

    private double solve(double[][] pts, double[][] aux, int l, int r)
    {
        if(r - l <= 3)
        {
            double best = Double.POSITIVE_INFINITY;
            for(int i = l; i < r; i++)
            {
                for(int j = i + 1; j < r; j++)
                {
                    double d = dist(pts[i], pts[j]);
                    if(d < best)
                    {
                        best = d;
                    }
                }
            }
            Arrays.sort(pts, l, r, (a, b) -> Double.compare(a[1], b[1]));
            return best;
        }

        int mid = l + (r - l) / 2;
        double midX = pts[mid][0];

        double d = Math.min(solve(pts, aux, l, mid), solve(pts, aux, mid, r));

        int i = l;
        int j = mid;
        int k = l;
        while(i < mid && j < r)
        {
            if(pts[i][1] <= pts[j][1])
            {
                aux[k++] = pts[i++];
            }
            else
            {
                aux[k++] = pts[j++];
            }
        }
        while(i < mid)
        {
            aux[k++] = pts[i++];
        }
        while(j < r)
        {
            aux[k++] = pts[j++];
        }
        System.arraycopy(aux, l, pts, l, r - l);

        int stripLen = 0;
        for(int idx = l; idx < r; idx++)
        {
            if(Math.abs(pts[idx][0] - midX) < d)
            {
                aux[stripLen++] = pts[idx];
            }
        }

        for(int a = 0; a < stripLen; a++)
        {
            for(int b = a + 1; b < stripLen; b++)
            {
                if(aux[b][1] - aux[a][1] >= d)
                {
                    break;
                }
                double cand = dist(aux[a], aux[b]);
                if(cand < d)
                {
                    d = cand;
                }
            }
        }

        return d;
    }

    public double minDistance(double[][] points)
    {
        Arrays.sort(points, (a, b) ->
        {
            int cmp = Double.compare(a[0], b[0]);
            return (cmp != 0) ? cmp : Double.compare(a[1], b[1]);
        });
        double[][] aux = new double[points.length][2];
        return solve(points, aux, 0, points.length);
    }
}