package edu.canisius.csc213.project1;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * UniqueHands class to analyze how long it takes to see every possible hand for different deck sizes and hand sizes.
 */
public class UniqueHands {
	private static final String CSV_FILE = "results.csv";
	private static final int PROGRESS_INTERVAL = 100000;

	static void main() throws IOException {
		int[] deckSizes = {24, 28}; // Deck sizes to test
		int[] handSizes = {6, 7}; // Hand sizes to test
		int trials = 5; // Number of trials per deck-hand combination

		IO.println("🃏 Deck Simulation: How long to see every possible hand?");
		IO.println("-".repeat(100));

		try (PrintWriter csv = new PrintWriter(new FileWriter(CSV_FILE))) {
			csv.println("Deck Size,Hand Size,Trial,Attempts,Time (s)");
			csv.flush();

			// TODO: Implement nested loops
			// Outer loop: Iterates through deck sizes (24, 28)
			// Inner loop: Iterates through hand sizes (6, 7)
			// Inside inner loop: Run 5 trials, track time and attempts, and compute averages.
			for (final int deckSize : deckSizes) {
				for (final int handSize : handSizes) {
					long totalAttempts = 0;
					double totalSeconds = 0;

					for (int i = 1; i <= trials; i++) {
						final long start = System.nanoTime();
						final long attempts = countAttemptsToSeeAllHands(deckSize, handSize);
						final double seconds = (System.nanoTime() - start) / 1000000000.0;
						totalAttempts += attempts;
						totalSeconds += seconds;

						IO.println("Deck Size: %d | Hand Size: %d | Trial %d | Attempts: %,d | Time: %.3fs"
								.formatted(deckSize, handSize, i, attempts, seconds));

						// Locale.US makes sure the decimal point is a "." in the CSV.
						csv.println(String.format(Locale.US, "%d,%d,%d,%d,%.3f",
								deckSize, handSize, i, attempts, seconds));
						csv.flush();
					}

					IO.println("✅ Deck Size: %d | Hand Size: %d | Avg Attempts: %,d | Avg Time: %.3fs"
							.formatted(deckSize, handSize, totalAttempts / trials, totalSeconds / trials));
					IO.println("-".repeat(100));
				}
			}
		}
	}

	// TODO: Implement countAttemptsToSeeAllHands()
	// TODO: Implement calculateTotalUniqueHands()
	public static long calculateTotalUniqueHands(final int deckSize, final int handSize) {
		if (handSize < 0 || handSize > deckSize) {
			return 0;
		}

		final int k = Math.min(handSize, deckSize - handSize);
		long outcome = 1;
		for (int i = 0; i < k; i++) {
			outcome = outcome * (deckSize - i) / (i + 1);

		}
		return outcome;
	}

	public static long countAttemptsToSeeAllHands(final int deckSize, final int handSize) {
		final long totalHands = calculateTotalUniqueHands(deckSize, handSize);

		final Set<Set<Card>> handsSeen = new HashSet<>();

		long attempts = 0;
		while (handsSeen.size() < totalHands) {
			final Deck deck = new Deck(deckSize);
			deck.shuffle();

			final Set<Card> hand = new HashSet<>();
			for (int i = 0; i < handSize; i++) {
				hand.add(deck.draw());
			}
			handsSeen.add(hand);
			attempts++;

		}
		return attempts;
	}
}