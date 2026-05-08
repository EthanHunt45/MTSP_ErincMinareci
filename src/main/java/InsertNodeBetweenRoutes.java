import java.util.List;

public class InsertNodeBetweenRoutes implements Move {
    @Override
    public boolean apply(Solution solution) {
        List<Depot> depots = solution.getDepots();
        int totalRoutes = 0;
        for (Depot d : depots) totalRoutes += d.getRoutes().size();
        if (totalRoutes < 2) return false;

        Depot d1 = depots.get(RandomUtils.getRandomInt(depots.size()));
        Route r1 = d1.getRoutes().get(RandomUtils.getRandomInt(d1.getRoutes().size()));

        Depot d2;
        Route r2;
        do {
            d2 = depots.get(RandomUtils.getRandomInt(depots.size()));
            r2 = d2.getRoutes().get(RandomUtils.getRandomInt(d2.getRoutes().size()));
        } while (r1 == r2);

        // İlk rotada en az 2'den fazla düğüm olmalı (Aksi halde 1 şehir kalır veya sıfırlanır, kural ihlali) 
        if (r1.getPath().size() <= 2) return false;

        int sourceIndex = RandomUtils.getRandomInt(r1.getPath().size());
        City sourceCity = r1.getPath().remove(sourceIndex);

        // İkinci rotaya ekleme
        if (r2.getPath().isEmpty()) {
            r2.getPath().add(sourceCity); // Aslında bu durum imkansız ama güvenceye alıyoruz
        } else {
            int destIndex = RandomUtils.getRandomInt(r2.getPath().size());
            r2.getPath().add(destIndex + 1, sourceCity);
        }

        return true;
    }

    @Override
    public String getName() { return "insertNodeBetweenRoutes"; }
}