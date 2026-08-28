package com.pack1;

abstract public class GirlF {
    String name;
    int money;
    public GirlF() {} //default constr
    public GirlF(String name, int money) {
        this.name = name;
        this.money = money;
    }

    public String getName() {
         return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getMoney() {
        return money;
    }
    public void setMoney(int moeny) {
        this.money = money;
    }

    abstract public void play();
}

    class wife extends GirlF {
        public void play() {
            System.out.println("마누라 됐다.");
        }
    }
