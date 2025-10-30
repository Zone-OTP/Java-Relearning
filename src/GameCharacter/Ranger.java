package GameCharacter;

public class Ranger extends Player {
    public Ranger() {
        hp = 90;
        armor = 7;
        gauge = 0;
        baseAttack = 20;
        superAttack = 30;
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
        hp += 5;
        gauge += 10;
        System.out.println("current armor is " + armor);

    }

    @Override
    public void useSuper(Player target) {
        if (gauge >= 20) {
            gauge -= 20;
            target.hp -= superAttack;
        } else {
            System.out.println("current gauge is " + gauge + "can't use super, NOTE: you lost this turn ");

        }

    }

    @Override
    public void buffSelf(Player target) {
        superAttack+=12;
        gauge += 5;
        System.out.println("current Base Attack is " + baseAttack);

    }

    @Override
    public void deBuffEnemy(Player target) {
        target.deBuffCount+=1;
    }
}
