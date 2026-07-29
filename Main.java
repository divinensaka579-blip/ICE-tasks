
void main() {

            int[][] sales = { {100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175} };
            String[] brands = {"NIKE", "ADIDAS", "REEBOK"};
            String[] quarters = {"Q1", "Q2", "Q3", "Q4"};

            int numBrands = brands.length;
            int numQuarters = sales.length;

            int[] totals = new int[numBrands];
            int[] max = new int[numBrands];
            int[] min = new int[numBrands];
            double[] averages = new double[numBrands];

            for(int b = 0; b < numBrands; b++){
                max[b] = sales[0][b];
                min[b] = sales[0][b];
            }

            System.out.println("***************************************");
            System.out.println("ULTIMATE SHOE SALES");
            System.out.println("***************************************");
            System.out.printf("%-10s", "QUARTER");
            for(int b = 0; b < brands.length; b++){
                System.out.printf("%-10s", brands[b]);
            }
            System.out.println();
            System.out.println("***************************************");

            for(int q = 0; q < numQuarters; q++){
                System.out.printf("%-10s", quarters[q]);
                for(int b = 0; b < numBrands; b++){
                    System.out.printf("%-10d", sales[q][b]);
                    totals[b] += sales[q][b];
                    if(sales[q][b] > max[b]){
                        max[b] = sales[q][b];
                    }
                    if(sales[q][b] < min[b]){
                        min[b] = sales[q][b];
                    }
                }
                System.out.println();
            }

            System.out.println("***************************************");

            for(int b = 0; b < numBrands; b++){
                averages[b] = totals[b] / (double)numQuarters;
            }

            System.out.printf("%-10s", "TOTAL:");
            for(int b = 0; b < numBrands; b++) System.out.printf("%-10d", totals[b]);
            System.out.println();

            System.out.printf("%-10s", "AVERAGE:");
            for(int b = 0; b < numBrands; b++) System.out.printf("%-10.1f", averages[b]);
            System.out.println();

            System.out.printf("%-10s", "MIN:");
            for(int b = 0; b < numBrands; b++) System.out.printf("%-10d", min[b]);
            System.out.println();

            System.out.printf("%-10s", "MAX:");
            for(int b = 0; b < numBrands; b++) System.out.printf("%-10d", max[b]);
            System.out.println();
            System.out.println("***************************************");
        }
