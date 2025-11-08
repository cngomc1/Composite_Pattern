package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome to our restaurant!");
        MenuItem jus = new MenuItem("jus d'orange", "Fait à base d'oranges fraichement cueillis",true, 500);
        MenuItem glace = new MenuItem("Glace au chocolat", "Glace gout chocolat",true, 500);
        MenuItem bierre = new MenuItem("33 export", "La boisson du pays",true, 1000);
        MenuItem friedRice = new MenuItem("Fried Rice", "Riz frit avec des condiments",true, 1000);
        MenuItem roti = new MenuItem("Roti de porc", "Viande de porc assaisoné avec des condiments du pays puis bouilli et fri saignant avant d'çetre plongé dans la sauce des émincées",false, 3000);
        MenuItem okok = new MenuItem("Okock baton", "Feuilles d'OKOCK servit avec des batons sucré ou salé selon vos préferences",false, 1000);

        Menu boisson = new Menu("Boissons", "Aide au raffraichissement");
        boisson.add(bierre);
        boisson.add(jus);

        Menu plat = new Menu("Plat principal", "A deguster comme plat de résitance");
        plat.add(roti);
        plat.add(friedRice);
        plat.add(okok);

        Menu menu_du_restaurant = new Menu("Menu du restaurant TOP Chef", "Apprètez vous à une explosion de saveurs");
        menu_du_restaurant.add(glace);
        menu_du_restaurant.add(boisson);
        menu_du_restaurant.add(plat);

        menu_du_restaurant.print();

    }
}