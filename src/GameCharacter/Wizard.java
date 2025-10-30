package GameCharacter;

public class Wizard extends Player {
    public Wizard() {
        hp = 80;
        armor = 5;
        gauge = 40;
        baseAttack = 25;
        superAttack = 50;
        turn = false;
    }


    @Override
    public void useAttack(Player target) {
        gauge += 20;
        if(target.armor < baseAttack){target.hp -= (baseAttack-(target.armor-target.deBuffCount));}
        else {System.out.println("targets armor is too high you did 0 damage: " +target.armor);}

    }

    @Override
    public void useDefend(Player target) {
        hp += 15;
        gauge += 5;
        System.out.println("current hp is " + hp);

    }

    @Override
    public void useSuper(Player target) {
        if (gauge > 100) {
            gauge -= 100;
            target.hp -= superAttack;
        } else {
            System.out.println("current gauge is " + gauge + "can't use super, NOTE: you lost this turn ");

        }

    }

    @Override
    public void buffSelf(Player target) {
        baseAttack+=17;
        System.out.println("current Base Attack is " + baseAttack);

    }

    @Override
    public void deBuffEnemy(Player target) {
        target.deBuffCount+=15;
    }
}
