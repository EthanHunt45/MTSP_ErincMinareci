public interface Move {
    /**
     * Hamleyi verilen çözüm üzerinde uygular.
     * @param solution Değiştirilecek olan derin kopyalanmış çözüm
     * @return Hamle başarılı ve geçerli bir şekilde uygulandıysa true döner
     */
    boolean apply(Solution solution);

    /**
     * Hamlenin adını döndürür (JSON çıktısında kazançları saymak için gerekecek)
     */
    String getName();
}