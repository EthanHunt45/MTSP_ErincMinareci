import java.util.List;

public class SwapNodesInRoute implements Move {

    @Override
    public boolean apply(Solution solution) {
        List<Depot> depots = solution.getDepots();
        if (depots.isEmpty()) return false;

        // Rastgele bir depot ve onun içinden rastgele bir rota seç
        Depot randomDepot = depots.get(RandomUtils.getRandomInt(depots.size()));
        List<Route> routes = randomDepot.getRoutes();
        if (routes.isEmpty()) return false;

        Route randomRoute = routes.get(RandomUtils.getRandomInt(routes.size()));
        List<City> path = randomRoute.getPath();

        // Yer değiştirmek için rotada en az 2 şehir olmalı
        if (path.size() < 2) return false;

        // Birbirinden farklı iki rastgele indeks seç
        int[] indices = RandomUtils.getTwoDistinctRandomNumbers(path.size());

        // Şehirleri takas et (Swap)
        City temp = path.get(indices[0]);
        path.set(indices[0], path.get(indices[1]));
        path.set(indices[1], temp);

        return true;
    }

    @Override
    public String getName() {
        return "swapNodesInRoute";
    }
}