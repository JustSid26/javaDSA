import java.util.*;
class FractKnapSack{
    
    static class Item{
        int weight;
        int profit;
        Item(int weight, int profit){
            this.weight = weight;
            this.profit = profit;
        }
    }

    public static double maxProfit(Item items[], int cap){
        Arrays.sort(items, (item1, item2) -> {
            double ratio1 = item1.profit/item1.weight;
            double ratio2 = item2.profit/item2.weight;
            return Double.compare(ratio2, ratio1);
        });

        double profit = 0;
        for(Item item:items){
            if(item.weight <= cap){
                cap = cap - item.weight;
                profit += item.profit;
            }else{
                double fraction = (double) cap / item.weight;
                profit += item.profit * fraction;
                break;
            }
        }
        return profit;
    }
    public static void main(String agrs[]){
        Item one = new Item(10, 60);
        Item two = new Item(20, 100);
        Item three = new Item(30, 120);
        Item items[] = {two, three, one};
        System.out.println(maxProfit(items, 50));
    }
}
