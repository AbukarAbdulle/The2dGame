package entity;

import java.util.Random;

import main.GamePanel;

public class NPC_OldMan extends Entity{
	
	
	public NPC_OldMan(GamePanel gp) {
		super(gp);
		
		direction = "down";
		speed = 1;
		
		getImage();
		setDialogue();
	}
    public void getImage() {
        
        up1 = setup("/npc/oldman_up_1",gp.tileSize,gp.tileSize);
        up2 = setup("/npc/oldman_up_2",gp.tileSize,gp.tileSize);
        down1 = setup("/npc/oldman_down_1",gp.tileSize,gp.tileSize);
        down2 = setup("/npc/oldman_down_2",gp.tileSize,gp.tileSize);
        left1 = setup("/npc/oldman_left_1",gp.tileSize,gp.tileSize);
        left2 = setup("/npc/oldman_left_2",gp.tileSize,gp.tileSize);
        right1 = setup("/npc/oldman_right_1",gp.tileSize,gp.tileSize);
        right2 = setup("/npc/oldman_right_2",gp.tileSize,gp.tileSize);
        
    }
    public void setDialogue() {
    	
    	dialogues[0] = "Hello, little Adventurer.";
    	dialogues[1] = "Perhaps, you've also come \nto this island to find the treasure.";
    	dialogues[2] = "You know, even I once came here \nas a young Wizard to find \nthis legendary treasure.";
    	dialogues[3] = "But after decades of searching, \nI gave up and now... ";
    	dialogues[4] = "I'm a bit too old \nfor taking an adventure. ";
    	dialogues[5] = "But I sense something from you, \nan unbending strong will.";
    	dialogues[6] = "Well, I wish you good Luck. \nMaybe you will be the one to find it.";
    	dialogues[7] = "Ahh, I almost forgot to tell you, \nplease be carefull where you go. \nThere are Traps and Monsters lurking around.";

    }
    public void setAction() {
    	
    	actionLockCounter ++;
    	
    	if(actionLockCounter == 120) {
        	
    		Random random = new Random();
        	int i = random.nextInt(100)+1;	// pick up a number from 1 to 100
        	
        	if(i<= 25) {
        		direction = "up";
        	}
        	if(i > 25 && i <= 50) {
        		direction = "down";
        	}
        	if(i > 50 && i <= 75) {
        		direction = "left";
        	}
        	if(i > 75 && i <= 100) {
        		direction = "right";
        		}
        	actionLockCounter = 0;
    	}
	}
    public void speak() {
    	
    	super.speak();
    }
}
    


