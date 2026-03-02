import java.util.List;

public class SubstitutionEvent {
    private final List<PlayerSwap> swaps;
    private final MatchTime matchTime;
    private final boolean isConcussion;
    private final boolean isHalftime;

    public SubstitutionEvent(List<PlayerSwap> swaps, MatchTime matchTime, boolean isConcussion, boolean isHalftime) {
        if (swaps == null || swaps.isEmpty()) {
            throw new IllegalArgumentException("Um evento de substituição deve conter pelo menos uma troca.");
        }
        this.swaps = swaps;
        this.matchTime = matchTime;
        this.isConcussion = isConcussion;
        this.isHalftime = isHalftime;
    }

    public List<PlayerSwap> getSwaps() { return swaps; }
    public MatchTime getMatchTime() { return matchTime; }
    public boolean isConcussion() { return isConcussion; }
    public boolean isHalftime() { return isHalftime; }
}