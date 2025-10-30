package GameCharacter;

public abstract class Player {
    public  int hp = 100;
    protected  int armor = 0;
    protected  int gauge = 0;
    protected  int baseAttack = 0;
    protected  int superAttack = 0;
    protected  int deBuffCount = 0;
    public  boolean turn = false;

    public void useAttack(Player target) {

    }

    public void useDefend(Player target) {

    }

    public void useSuper(Player target) {

    }

    public void buffSelf(Player target) {

    }

    public void deBuffEnemy(Player target) {

    }




}
