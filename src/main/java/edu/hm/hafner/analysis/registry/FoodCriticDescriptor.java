package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.FoodcriticParser;

/**
 * A descriptor for Foodcritic.
 *
 * @author Lorenz Munsch
 */
class FoodCriticDescriptor extends ParserDescriptor {

    private static final String ID = "foodcritic";

    private static final String NAME = "Foodcritic";

    FoodCriticDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
