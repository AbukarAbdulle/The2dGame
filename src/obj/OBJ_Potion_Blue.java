package obj;

import entity.Entity;
import main.GamePanel;

public class OBJ_Potion_Blue extends Entity{
		
		GamePanel gp;
		int value = 1;
	
		public OBJ_Potion_Blue(GamePanel gp) {
			super(gp);
			
			this.gp = gp;
			
			type = type_consumable;
			name = "Blue Potion";
			down1 = setup("/objects/potion_blue",gp.tileSize,gp.tileSize);
			description = "[Blue Potion]\nA holy Potion. \nIncreases your Strenght by " + value + ".";
		}
		public void use(Entity entity) {
			
			gp.gameState = gp.dialogueState;
			gp.ui.currentDialogue = "You are drinking a " + name + "!\n"
					+ "Your Strength has increased by " + value + ".";
			entity.attack += value;
			gp.playSE(2);
		}
}
