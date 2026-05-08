import java.util.List;

public class SwapHubWithNodeInRoute implements Move {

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

        if (path.isEmpty()) return false;

        // Rotadan rastgele bir şehir seç
        int randomCityIndex = RandomUtils.getRandomInt(path.size());
        City cityToSwap = path.get(randomCityIndex);

        // Depot şehri (hub) ile rotadaki şehri yer değiştir
        City oldHub = randomDepot.getHub();
        randomDepot.setHub(cityToSwap);
        path.set(randomCityIndex, oldHub);

        return true;
    }

    @Override
    public String getName() {
        return "swapHubWithNodeInRoute";
    }
}