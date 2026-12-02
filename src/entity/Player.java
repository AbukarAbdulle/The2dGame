package entity;

import main.KeyHandler;
import obj.OBJ_Fireball;
import obj.OBJ_Key;
import obj.OBJ_Shield_Wood;
import obj.OBJ_Sword_Normal;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;


import main.GamePanel;

public class Player extends Entity{

	
    KeyHandler keyH;
    
    public final int screenX;
    public final int screenY;
    int standCounter = 0;
    public boolean attackCanceled = false;
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;
    int hasKey = 0;
   
    public Player(GamePanel gp, KeyHandler keyH) {
    	
    	super(gp);
        

        this.keyH = keyH;
        
        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);
        
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 32;
        solidArea.height = 32;
        
        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
        setItems();
    }
    public void setDefaultValues( ) {
        
        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "down";
        
        //PLAYER STATUS
        level = 1;
        maxLife = 6;
        life = maxLife;
        strength = 1; // Je grösser seine Kraft desto mehr Schaden macht er
        dexterity = 1; // Je besser seine Abwehr desto weniger Schaden bekommt er
        exp = 0;
        nextLevelExp = 5;
        coin = 0;
        currentWeapon = new OBJ_Sword_Normal(gp);
        currentShield = new OBJ_Shield_Wood(gp);
        projectile = new OBJ_Fireball(gp);
        attack = getAttack(); // Seine Angriffskraft wird von Strength bestimmt
        defense = getDefense(); // Seine Abwehr wird von dexterity bestimmt
    }
    public void setDefaultPositions() {
    	
    	worldX = gp.tileSize * 23;
    	worldY = gp.tileSize * 21;
    	direction = "down";
    }
    public void restoreLifeandMana() {
    	
    	life = maxLife;
//    	mana = maxMana;
    	invincible = true;
    	
    }
    public void setItems() {
    	
    	inventory.clear();
    	inventory.add(currentWeapon);
    	inventory.add(currentShield);
    }
    public int getAttack() {
    	attackArea = currentWeapon.attackArea;
    	return attack = strength*currentWeapon.attackValue;
    }
    public int getDefense() {
    	attackArea = currentWeapon.attackArea;
    	return defense = dexterity*currentShield.defenseValue;
    }
    public void getPlayerImage() {
        
        up1 = setup("/player/boy_up_1",gp.tileSize,gp.tileSize);
        up2 = setup("/player/boy_up_2",gp.tileSize,gp.tileSize);
        down1 = setup("/player/boy_down_1",gp.tileSize,gp.tileSize);
        down2 = setup("/player/boy_down_2",gp.tileSize,gp.tileSize);
        left1 = setup("/player/boy_left_1",gp.tileSize,gp.tileSize);
        left2 = setup("/player/boy_left_2",gp.tileSize,gp.tileSize);
        right1 = setup("/player/boy_right_1",gp.tileSize,gp.tileSize);
        right2 = setup("/player/boy_right_2",gp.tileSize,gp.tileSize);
        
    }
    public void getPlayerAttackImage() {
    	
    	if(currentWeapon.type == type_sword) {
    		
        	attackUp1 = setup("/player/boy_attack_up_1",gp.tileSize,gp.tileSize*2);
        	attackUp2 = setup("/player/boy_attack_up_2",gp.tileSize,gp.tileSize*2);
        	
        	attackDown1 = setup("/player/boy_attack_down_1",gp.tileSize,gp.tileSize*2);
        	attackDown2 = setup("/player/boy_attack_down_2",gp.tileSize,gp.tileSize*2);
        	
        	attackLeft1 = setup("/player/boy_attack_left_1",gp.tileSize*2,gp.tileSize);
        	attackLeft2 = setup("/player/boy_attack_left_2",gp.tileSize*2,gp.tileSize);
        	
        	attackRight1 = setup("/player/boy_attack_right_1",gp.tileSize*2,gp.tileSize);
        	attackRight2 = setup("/player/boy_attack_right_2",gp.tileSize*2,gp.tileSize);
    	}
    	
    	if(currentWeapon.type == type_axe) {
        	attackUp1 = setup("/player/boy_axe_up_1",gp.tileSize,gp.tileSize*2);
        	attackUp2 = setup("/player/boy_axe_up_2",gp.tileSize,gp.tileSize*2);
        	
        	attackDown1 = setup("/player/boy_axe_down_1",gp.tileSize,gp.tileSize*2);
        	attackDown2 = setup("/player/boy_axe_down_2",gp.tileSize,gp.tileSize*2);
        	
        	attackLeft1 = setup("/player/boy_axe_left_1",gp.tileSize*2,gp.tileSize);
        	attackLeft2 = setup("/player/boy_axe_left_2",gp.tileSize*2,gp.tileSize);
        	
        	attackRight1 = setup("/player/boy_axe_right_1",gp.tileSize*2,gp.tileSize);
        	attackRight2 = setup("/player/boy_axe_right_2",gp.tileSize*2,gp.tileSize);
    	}
      	
    }
    
    public void update() {
        if(attacking) {
            attacking();
        } else {
            if(keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed || keyH.enterPressed) {
                if(keyH.upPressed) {
                    direction = "up";
                } else if(keyH.downPressed) {
                    direction = "down";
                } else if(keyH.leftPressed) {
                    direction = "left";
                } else if(keyH.rightPressed) {
                    direction = "right";
                }

                // Check Tile Collision
                collisionOn = false;
                gp.cChecker.checkTile(this);

                // Check Object Collision
                int objIndex = gp.cChecker.checkObjekt(this, true);
                pickUpObjekt(objIndex);

                // Check NPC Collision
                int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
                interactNPC(npcIndex);

                // Check Monster Collision
                int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
                contactMonster(monsterIndex);

                // Check Event
                gp.eHandler.checkEvent();

                // If no collision, player can move
                if(!collisionOn && !keyH.enterPressed) {
                    switch(direction) {
                        case "up": worldY -= speed; break;
                        case "down": worldY += speed; break;
                        case "left": worldX -= speed; break;
                        case "right": worldX += speed; break;
                    }
                }

                if(keyH.enterPressed && !attackCanceled) {
                    gp.playSE(8);
                    attacking = true;
                    spriteCounter = 0;
                }

                attackCanceled = false;
                gp.keyH.enterPressed = false;

                spriteCounter++;
                if(spriteCounter > 12) {
                    spriteNum = (spriteNum == 1) ? 2 : 1;
                    spriteCounter = 0;
                }
            }
        }

        if(gp.keyH.shotKeyPressed && !projectile.alive && shotAvailableCounter == 30) {
            // Set default coordinates, direction and user
            projectile.set(worldX, worldY, direction, true, this);
            
            // Add it to the array list
            gp.projectileList.add(projectile);
            
            shotAvailableCounter = 0;
            
            gp.playSE(11);
        }

        // This needs to be outside of key if statement
        if(invincible) {
            invincibleCounter++;
            if(invincibleCounter > 100) {
                invincible = false;
                invincibleCounter = 0;
            }
        }

        if(shotAvailableCounter < 30) {
            shotAvailableCounter++;
        }

        if(life > maxLife) {
            life = maxLife;
        }

        if(life <= 0) {
            gp.gameState = gp.gameOverState;
            gp.ui.commandNum = -1;
            gp.stopMusic();
            gp.playSE(12);
        }
    }
   public void	attacking() {
	   
	   spriteCounter++;
	   
	   if(spriteCounter <= 5) {
		   spriteNum = 1;
	   }
	   if(spriteCounter > 5 && spriteCounter <= 25) {
		   spriteNum = 2;
		   
		   // Save the current worldX, worldY, solidArea
		   int currentWorldX = worldX;
		   int currentWorldY = worldY;
		   int solidAreaWidth = solidArea.width;
		   int solidAreaHeight = solidArea.height;
		   
		   // Korrigiere Players worldX, worldY for the attackArea
		   switch(direction) {
		   case "up": worldY -= attackArea.height; break;
		   case "down": worldY += gp.tileSize; break;
		   case "left": worldX -= attackArea.width; break;
		   case "right": worldX += gp.tileSize; break;
		   }
		   // attackArea wird zu solidArea
		   solidArea.width = attackArea.width;
		   solidArea.height = attackArea.height;
		   
		   //Überprüfe Monster collision mit der geupdateten worldX, worldY und solidArea Funktionen.
		   int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
		   damageMonster(monsterIndex, attack);
		   
		   // After checking Collision, restore the original Data
		   worldX = currentWorldX;
		   worldY = currentWorldY;
		   solidArea.width = solidAreaWidth;
		   solidArea.height = solidAreaHeight;
		   
	   }
	   if(spriteCounter > 25) {
		   spriteNum = 1;
		   spriteCounter = 0;
		   attacking = false;
	   }
    }
    public void pickUpObjekt(int i) {
        if (i != 999) {
        	if (i != 999) {
        		//Pick up only Items
            	if(gp.obj[i].type == type_pickupOnly) {
            		
            		gp.obj[i].use(this);
            		gp.obj[i] = null;
            	}
            	
        	    String objectName = gp.obj[i].name;
        	    
        	    switch(objectName) {
        	    case "Key":
        	        hasKey++;
        	        inventory.add(gp.obj[i]);
        	        gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	    case "Door":
        	        if (hasKey > 0) {
        	            // Suche den Schlüssel im Inventar und entferne ihn
        	            for (int j = 0; j < inventory.size(); j++) {
        	                if (inventory.get(j) instanceof OBJ_Key) {
        	                    inventory.remove(j);
        	                    break; // Nur einen Schlüssel entfernen
        	                }
        	            }
        	            gp.playSE(3);
        	            gp.obj[i] = null;
        	            hasKey--;
        	        }else {
        	        	gp.playSE(13);
        	        }
        	        break;
        	        
        	    case "Red Potion":
        	    	inventory.add(gp.obj[i]);
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Blue Potion":
        	    	inventory.add(gp.obj[i]);
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Woodcutter's Axe":
        	    	inventory.add(gp.obj[i]);
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Speed Boots":
        	    	inventory.add(gp.obj[i]);
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Blue Shield":
        	    	inventory.add(gp.obj[i]);
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Bronze Coin":
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Heart":
        	        gp.obj[i].use(this); // 'this' refers to the player entity
        	    	gp.playSE(1);
        	        gp.ui.addMessage("You got a " + gp.obj[i].name + "!");
        	        gp.obj[i] = null;
        	        break;
        	        
        	    case "Chest":
        	    	gp.gameState = gp.EndState;
        	    	gp.playSE(4);
        	    	gp.stopMusic();
        	    }
        	}

        }
        	
    }
    public void interactNPC(int i) {
  		if(gp.keyH.enterPressed == true) {
  	    	if (i != 999) {
  	    		attackCanceled = true;
  	    		gp.gameState = gp.dialogueState;
  	    		gp.npc[i].speak();
  	        }
  		}

    }
    // Getting hit by a monster
    public void contactMonster(int i) {
    	
    	if(i != 999) {
    		if(invincible == false && gp.monster[i].dying == false) {
    			gp.playSE(7);
    			
    			int damage = gp.monster[i].attack - defense;
    			if(damage < 0) {
    				damage = 0;
    			}
    			
        		life -= damage;
    			gp.ui.addMessage("- " + damage + " Life!");
        		invincible = true;
    		}
    	}
    }
    //Hitting a monster
    public void damageMonster(int i, int attack) {
    	
    	if(i != 999) {
    		if(gp.monster[i].invincible == false) {
    			
    			gp.playSE(6);
    			
    			int damage = attack - gp.monster[i].defense;
    			if(damage < 0) {
    				damage = 0;
    			}
    			
    			gp.monster[i].life -= damage;
    			gp.ui.addMessage(damage + " damage!");
    			
    			gp.monster[i].invincible = true;
    			gp.monster[i].damageReaction();
    			
    			if(gp.monster[i].life <= 0) {
    				gp.monster[i].dying = true;
    				gp.ui.addMessage("you killed a " + gp.monster[i].name + "!");
    				gp.ui.addMessage("Exp + " + gp.monster[i].exp);
    				exp+= gp.monster[i].exp;
    				checkLevelUp();
    			}
    		}
    	}
    }
    
    public void checkLevelUp() {
    	
    	if(exp >= nextLevelExp) {
    		
    		level++;
    		nextLevelExp = nextLevelExp*2;
    		maxLife += 2;
    		life = maxLife;
    		strength++;
//    		dexterity++;
    		attack = getAttack();
    		defense = getDefense();
    		
    		gp.playSE(9);
    		gp.gameState = gp.dialogueState;
    		gp.ui.currentDialogue = "You are now Level "+ level +"!\n"
    				+ "You feel stronger!";
    	}
    }
    public void selectItem() {
    	
    	int itemIndex = gp.ui.getItemIndexOnSlot();
    	
    	if(itemIndex < inventory.size()) {
    		
    		Entity selectedItem = inventory.get(itemIndex);
    		
    		if(selectedItem.type == type_sword || selectedItem.type == type_axe) {
    			
    			currentWeapon = selectedItem;
    			attack = getAttack();
    			getPlayerAttackImage();
    		}
    		if(selectedItem.type == type_shield) {
    			
    			currentShield = selectedItem;
    			defense = getDefense();
    		}
    		if(selectedItem.type == type_consumable) {
    			
    			selectedItem.use(this);
    			inventory.remove(itemIndex);
    		}
    	}
    }
    public void damagePlayer(int attack) {
    	
    }
    public void draw(Graphics2D g2) {
    	
        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        switch(direction) {
            case "up":
            	if(attacking == false) {
                    if(spriteNum == 1) {image = up1;}
                    if(spriteNum == 2) {image = up2;}
            	}
            	if(attacking == true) {
            		tempScreenY = screenY - gp.tileSize;
                    if(spriteNum == 1) {image = attackUp1;}
                    if(spriteNum == 2) {image = attackUp2;}	
            	}
                break;
                
            case "down":
            	if(attacking == false) {
                    if(spriteNum == 1) {image = down1;}
                    if(spriteNum == 2) {image = down2;}   
            	}
            	if(attacking == true) {
                    if(spriteNum == 1) {image = attackDown1;}
                    if(spriteNum == 2) {image = attackDown2;}   
            	}
                break;
                
            case "left":
            	if(attacking == false) {
                    if(spriteNum == 1) {image = left1;}
                    if(spriteNum == 2) {image = left2;}
            	}
            	if(attacking == true) {
            		tempScreenX = screenX - gp.tileSize;
                    if(spriteNum == 1) { image = attackLeft1;}
                    if(spriteNum == 2) {image = attackLeft2;}
            	}
                break;
                
            case "right":
            	if(attacking == false) {
                    if(spriteNum == 1) {image = right1;}
                    if(spriteNum == 2) {image = right2;}
            	}
            	if(attacking == true) {
                    if(spriteNum == 1) {image = attackRight1;}
                    if(spriteNum == 2) {image = attackRight2;}
            	}
                break;
        }
        
        if(invincible == true) {
        	g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
        }
        

        g2.drawImage(image, tempScreenX, tempScreenY,  null);
        
        // Reset alpha
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        
//        // DEBUG
//        g2.setFont(new Font("Arial", Font.PLAIN, 26));    
//        g2.setColor(Color.white);
//        g2.drawString("Invincible: " + invincibleCounter, 10,400);
    }
    
}