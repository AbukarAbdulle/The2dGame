package obj;

import entity.Entity;
import main.GamePanel;

public class OBJ_Bootss extends Entity{
	
	
	public OBJ_Bootss(GamePanel gp) {
		super(gp);
		
		type = type_consumable;
		name = "Bootss";
		down1 = setup("/objects/bootss",gp.tileSize,gp.tileSize);
	}
}
