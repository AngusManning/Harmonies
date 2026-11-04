package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import manning.angus.harmonies.gamelogic.card.Card;

public class CardHandView extends SelectableCollectionView<Card, CardView> {
    private int cardHeight;
    private int cardWidth;

    public CardHandView(@NamedArg("cardHeight") int cardHeight, @NamedArg("cardWidth") int cardWidth, @NamedArg("toggleGroup") ToggleGroup toggleGroup) {
        super(toggleGroup);
        this.cardHeight = cardHeight;
        this.cardWidth = cardWidth;
    }

    public CardHandView(@NamedArg("cardHeight") int cardHeight, @NamedArg("cardWidth") int cardWidth) {
        this(cardHeight, cardWidth, new ToggleGroup());
    }

    @Override
    protected CardView newView(Card card) {
        CardView cardView = new CardView(card, cardWidth, cardHeight);
        if (toggleGroup != null) {
            cardView.setToggleGroup(toggleGroup);
        }
        return cardView;
    }
}
