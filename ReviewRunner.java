class ReviewRunner {
  public static void main(String[] args)
  {
      // 1. Define the list of reviews here:
      String[] coffeeReviews = {
         "This coffee is absolutely amazing! The aroma is wonderful and the taste is rich and smooth.",
          "I can't stand this coffee. It's bitter and weak, a terrible start to my morning.",
          "A decent cup of coffee, nothing spectacular but certainly gets the job done.",
          "Best coffee I've ever had. So flavorful and perfectly brewed.",
          "Tastes like burnt tires. I regret this purchase.",
          "It was just okay, a little too acidic for my liking.",
          "Smooth and delightful! A truly excellent coffee experience.",
          "Too strong and the aftertaste is unpleasant.",
          "Perfectly balanced and a great boost of energy.",
          "A disappointing, watery mess. Zero flavor.",
          "This is truly wonderful coffee, I highly recommend it.",
          "Meh. It's not bad, but I wouldn't go out of my way for it.",
          "I love this coffee! It's the highlight of my day.",
          "Absolutely repulsive. The worst coffee I've ever tasted.",
          "Good value for the price and surprisingly great taste.",
          "Very weak and flavorless. A waste of money.",
          "Exquisite! I look forward to my morning cup every day.",
          "Extremely bitter, almost undrinkable.",
          "A solid, reliable, and delicious coffee.",
          "The worst. I'm switching brands immediately."
     


      };


      double totalSentiment = 0.0;
     
      System.out.println("--- Coffee Review Sentiment Analysis ---");
      System.out.println("Review | Sentiment Value");
      System.out.println("--------------------------------------");


      // 2. Run through the reviews and calculate sentiment:
      for (String review : coffeeReviews) {
          double sentimentValue = Review.getReviewSentiment(review);
          totalSentiment += sentimentValue;
         
          // Limit review preview to 40 characters for cleaner output
          String displayReview = review.length() > 40 ? review.substring(0, 37) + "..." : review;
          System.out.printf("%s | %.3f%n", displayReview, sentimentValue);
      }


      // 3. Evaluate the total sentiment and print the answer:
      double averageSentiment = totalSentiment / coffeeReviews.length;


      System.out.println("--------------------------------------");
      System.out.printf("Total Sentiment: %.3f%n", totalSentiment);
      System.out.printf("Average Sentiment: %.3f%n", averageSentiment);


      String answer;
      if (averageSentiment > 0.2) {
          answer = "Yes, overall, people **strongly like** coffee based on these reviews. 👍";
      } else if (averageSentiment > 0.05) {
          answer = "Yes, overall, people **like** coffee based on these reviews. 😊";
      } else if (averageSentiment < -0.2) {
          answer = "No, overall, people **strongly dislike** coffee based on these reviews. 👎";
      } else if (averageSentiment < -0.05) {
          answer = "No, overall, people **dislike** coffee based on these reviews. 🙁";
      } else {
          answer = "Overall sentiment is **neutral**; opinions are mixed. 😐";
      }
     
      System.out.println("\n**Conclusion to the question 'Do people like coffee?':**");
      System.out.println(answer);
  }
}
