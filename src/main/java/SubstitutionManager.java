import java.util.ArrayList;
import java.util.List;

public class SubstitutionManager {
    private int windowsAvailable = 3;
    private int subsAvailable = 5;
    private int concussionSubsAvailable = 0;
    private final List<SubstitutionEvent> eventsMade = new ArrayList<>();

    public boolean canSub(SubstitutionEvent event) {
        int numberOfSwaps = event.getSwaps().size();

        if (event.isConcussion()) {
            return this.concussionSubsAvailable >= numberOfSwaps;
        }

        if (this.subsAvailable < numberOfSwaps) {
            return false;
        }

        if (event.isHalftime()) {
            return true;
        }

        return this.windowsAvailable > 0;
    }

    public void registerSub(SubstitutionEvent event) {
        if (!canSub(event)) {
            throw new IllegalStateException("Substituição inválida: limites de janela ou de jogadores excedidos.");
        }

        int numberOfSwaps = event.getSwaps().size();

        if (event.isConcussion()) {
            this.concussionSubsAvailable -= numberOfSwaps;
        } else {
            this.subsAvailable -= numberOfSwaps;

            if (!event.isHalftime()) {
                this.windowsAvailable--;
            }
        }

        this.eventsMade.add(event);
    }

}