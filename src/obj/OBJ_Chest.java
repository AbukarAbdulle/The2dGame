package obj;

import entity.Entity;
import main.GamePanel;

public class OBJ_Chest extends Entity{
	
	GamePanel gp;
	
	public OBJ_Chest(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		collision = true;
		name = "Chest";
		down1 = setup("/objects/chest",gp.tileSize,gp.tileSize);
	}

}
