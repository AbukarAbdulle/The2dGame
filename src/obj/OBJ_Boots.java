package obj;

import entity.Entity;
import main.GamePanel;

public class OBJ_Boots extends Entity{
		
		GamePanel gp;
		int value = 1;
	
		public OBJ_Boots(GamePanel gp) {
			super(gp);
			
			this.gp = gp;
			
			type = type_consumable;
			name = "Speed Boots";
			down1 = setup("/objects/boots",gp.tileSize,gp.tileSize);
			description = "[Speed Boots]\nA special par Boots. \nIncreases your speed by " + value + ".";
		}
		public void use(Entity entity) {
			
			gp.gameState = gp.dialogueState;
			gp.ui.currentDialogue = "You are using a " + name + "!\n"
					+ "Your speed has increased by " + value + ".";
			entity.speed += value;
			gp.playSE(2);
		}
}
