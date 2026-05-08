import com.lexicalscope.jewel.cli.Option;

public interface TSPArgs {

    @Option(shortName = "d", description = "Number of depots")
    int getDepots();

    @Option(shortName = "s", description = "Number of salesmen per depot")
    int getSalesmen();

    @Option(shortName = "v", description = "Verbose mode (print city names instead of indices)", defaultToNull = true)
    boolean isVerbose();
}