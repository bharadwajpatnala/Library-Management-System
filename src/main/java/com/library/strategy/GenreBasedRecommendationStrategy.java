package com.library.strategy;

import com.library.model.*;
import java.util.*;

/** Strategy Pattern: recommends titles matching genres in a patron's borrowing history. */
public class GenreBasedRecommendationStrategy implements RecommendationStrategy {
    public List<Book> recommend(Patron patron, Collection<Book> catalogue, int limit) {
        Set<String> borrowedIsbns = new HashSet<>();
        Map<String, Integer> genreScores = new HashMap<>();
        for (BorrowingRecord record : patron.getBorrowingHistory()) borrowedIsbns.add(record.getIsbn());

        for (Book book : catalogue) {
            if (borrowedIsbns.contains(book.getIsbn()))
                genreScores.put(book.getGenre(), genreScores.getOrDefault(book.getGenre(), 0) + 1);
        }

        List<Book> recommendations = new ArrayList<>();
        for (Book book : catalogue)
            if (!borrowedIsbns.contains(book.getIsbn())) recommendations.add(book);

        recommendations.sort((a, b) -> Integer.compare(
                genreScores.getOrDefault(b.getGenre(), 0),
                genreScores.getOrDefault(a.getGenre(), 0)));
        if (recommendations.size() > limit)
            return new ArrayList<>(recommendations.subList(0, limit));
        return recommendations;
    }
}
