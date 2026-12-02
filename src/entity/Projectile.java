package entity;

import main.GamePanel;

public class Projectile extends Entity{
	
	Entity user;
	
	public Projectile(GamePanel gp) {
		super(gp);
	}
	
	public void set(int worldX, int worldY, String direction, boolean alive, Entity user) {
		
		this.worldX = worldX;
		this.worldY = worldY;
		this.direction = direction;
		this.alive = alive;
		this.user = user;
		this.life = this.maxLife;		
		
	}
	public void update() {
	    if (user == gp.player) {
	        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
	        if (monsterIndex != 999) {
	            gp.player.damageMonster(monsterIndex, attack);
	            alive = false;
	        }
	    } else {
	        boolean contactPlayer = gp.cChecker.checkPlayer(this);
	        if (!gp.player.invincible && contactPlayer) {
	            damagePlayer(attack);
	            alive = false;
	        }
	    }

	    // Check collision with the environment
	    collisionOn = false;
	    gp.cChecker.checkTile(this);
	    if (collisionOn) {
	        alive = false;
	    }

	    // Move the projectile
	    switch (direction) {
	        case "up": worldY -= speed; break;
	        case "down": worldY += speed; break;
	        case "left": worldX -= speed; break;
	        case "right": worldX += speed; break;
	    }

	    // Decrease life
	    life--;
	    if (life <= 0) {
	        alive = false;
	    }

	    // Animate sprite
	    spriteCounter++;
	    if (spriteCounter > 12) {
	        spriteNum = (spriteNum == 1) ? 2 : 1;
	        spriteCounter = 0;
	    }
	}
}
