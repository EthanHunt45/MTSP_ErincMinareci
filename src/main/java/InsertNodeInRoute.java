import java.util.List;

public class InsertNodeInRoute implements Move {
    @Override
    public boolean apply(Solution solution) {
        List<Depot> depots = solution.getDepots();
        Depot randomDepot = depots.get(RandomUtils.getRandomInt(depots.size()));
        List<Route> routes = randomDepot.getRoutes();
        if (routes.isEmpty()) return false;

        Route randomRoute = routes.get(RandomUtils.getRandomInt(routes.size()));
        List<City> path = randomRoute.getPath();

        // Kurallara göre sadece 2'den fazla düğümü olan rotalarda geçerli 
        if (path.size() <= 2) return false;

        int[] indices = RandomUtils.getTwoDistinctRandomNumbers(path.size());
        int sourceIndex = indices[0];
        int destIndex = indices[1];

        // Kaynağı sil (Silince listenin boyutu 1 azalacak)
        City sourceCity = path.remove(sourceIndex);

        // Eğer sildiğimiz öğe, hedeften önceyse, hedefin indeksi 1 birim sola kayar
        if (sourceIndex < destIndex) {
            destIndex--;
        }

        // Hedefin hemen sağına ekle 
        path.add(destIndex + 1, sourceCity);

        return true;
    }

    @Override
    public String getName() { return "insertNodeInRoute"; }
}