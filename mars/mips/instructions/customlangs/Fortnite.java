package mars.mips.instructions.customlangs;
import mars.mips.hardware.*;
import mars.*;
import mars.util.*;
import mars.mips.instructions.*;
import java.util.Random;
import mars.simulator.*;

public class Fortnite extends CustomAssembly {

    @Override
    public String getName() {
        return "Fortnite Assembly";
    }

    @Override
    public String getDescription() {
        return "Assembly language to let you use Fortnite commands";
    }

    @Override
    protected void populate(){
            instructionList.add(
                    new BasicInstruction("OpenChest", "Open the normal chest that grants you 3 loot items and extra ammo that are stored $v0-$v3",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 000010",
                            new SimulationCode() {
                                public void simulate(ProgramStatement statement) throws ProcessingException {
                                    Random rand = new Random();

                                    int weapon = rand.nextInt(25);
                                    RegisterFile.updateRegister(8, weapon);
                                    switch (weapon) {
                                        case 0:
                                            SystemIO.printString("You got a grey pump\n" );
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                        case 1:
                                            SystemIO.printString("You got a green pump\n");
                                            RegisterFile.updateRegister(13, 8); // updates $t5 to have 8 ammo
                                            break;
                                        case 2:
                                            SystemIO.printString("You got a blue pump\n");
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                        case 3:
                                            SystemIO.printString("You got a purple pump\n");
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                        case 4:
                                            SystemIO.printString("You got a gold pump\n");
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                        case 5:
                                            SystemIO.printString("You got a grey ar\n");
                                            RegisterFile.updateRegister(18, 30); //updates $t5 to have 30 ammo
                                            break;
                                        case 6:
                                            SystemIO.printString("You got a green ar\n");
                                            RegisterFile.updateRegister(18, 30);
                                            break;
                                        case 7:
                                            SystemIO.printString("You got a blue ar\n");
                                            RegisterFile.updateRegister(18, 30);
                                            break;
                                        case 8:
                                            SystemIO.printString("You got a purple scar\n");
                                            RegisterFile.updateRegister(18, 30);
                                            break;
                                        case 9:
                                            SystemIO.printString("You got a gold scar\n");
                                            RegisterFile.updateRegister(18, 30);
                                            break;
                                        case 10:
                                            SystemIO.printString("You got a grey pistol\n");
                                            RegisterFile.updateRegister(19, 20); //updates $t5 to have 20 light ammo
                                            break;
                                        case 11:
                                            SystemIO.printString("You got a green pistol\n");
                                            RegisterFile.updateRegister(19, 20);
                                            break;
                                        case 12:
                                            SystemIO.printString("You got a blue pistol\n");
                                            RegisterFile.updateRegister(19, 20);
                                            break;
                                        case 13:
                                            SystemIO.printString("You got a blue sniper\n");
                                            RegisterFile.updateRegister(20, 6); // updayes $t5 to have 6 heavy ammo
                                            break;
                                        case 14:
                                            SystemIO.printString("You got a purple sniper\n");
                                            RegisterFile.updateRegister(20, 6);
                                            break;
                                        case 15:
                                            SystemIO.printString("You got a gold sniper\n");
                                            RegisterFile.updateRegister(20, 6); // updates $t5 to have 1 rocket ammo
                                            break;
                                        case 16:
                                            SystemIO.printString("You got a purple launcher\n");
                                            RegisterFile.updateRegister(21, 1);
                                            break;
                                        case 17:
                                            SystemIO.printString("You got a gold launcher\n");
                                            RegisterFile.updateRegister(21, 1);
                                            break;
                                        case 18:
                                            SystemIO.printString("You got a grey smg\n");
                                            RegisterFile.updateRegister(19, 20); //updates $t5 to have 20 light ammo
                                            break;
                                        case 19:
                                            SystemIO.printString("You got a green smg\n");
                                            RegisterFile.updateRegister(19, 20);
                                            break;
                                        case 20:
                                            SystemIO.printString("You got a purple smg\n");
                                            RegisterFile.updateRegister(19, 20);
                                            break;
                                        case 21:
                                            SystemIO.printString("You got a gold smg\n");
                                            RegisterFile.updateRegister(19, 20);
                                            break;
                                        case 22:
                                            SystemIO.printString("You got a grey tactical shotgun\n");
                                            RegisterFile.updateRegister(13, 8); // updates $t5 to have 8 ammo
                                            break;
                                        case 23:
                                            SystemIO.printString("You got a green tactical shotgun\n");
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                        case 24:
                                            SystemIO.printString("You got a blue tactical shotgun\n");
                                            RegisterFile.updateRegister(13, 8);
                                            break;
                                    }
                                    int healing = rand.nextInt(6);
                                    RegisterFile.updateRegister(9, healing); //$t1 healing type
                                    switch (healing) {
                                        case 0:
                                            SystemIO.printString("You got a 3 mini shields\n");
                                            RegisterFile.updateRegister(14, 3);
                                            break;
                                        case 1:
                                            SystemIO.printString("You got a 1 big shield\n");
                                            RegisterFile.updateRegister(22, 1);
                                            break;
                                        case 2:
                                            SystemIO.printString("You got a 1 medkit\n");
                                            RegisterFile.updateRegister(23, 1);
                                            break;
                                        case 3:
                                            SystemIO.printString("You got a 5 bandages\n");
                                            RegisterFile.updateRegister(24, 5);
                                            break;
                                        case 4:
                                            SystemIO.printString("You got a slurp juice\n");
                                            RegisterFile.updateRegister(25, 1);
                                            break;
                                        case 5:
                                            SystemIO.printString("You got a chug jug\n");
                                            RegisterFile.updateRegister(26, 1);
                                            break;
                                    }

                                    int material = rand.nextInt(3); // one for each type wood brick metsal
                                    int amt = 30; // standard 30 mats given
                                    switch (material) {
                                        case 0:
                                            int wood = RegisterFile.getValue(15) + amt;
                                            RegisterFile.updateRegister(15, wood);
                                            SystemIO.printString("You got 30 wood\n");
                                            break;
                                        case 1:
                                            int brick = RegisterFile.getValue(16) + amt;
                                            RegisterFile.updateRegister(16, brick);
                                            SystemIO.printString("You got 30 brick\n");
                                            break;
                                        case 2:
                                            int metal = RegisterFile.getValue(17) + amt;
                                            RegisterFile.updateRegister(17, metal);
                                            SystemIO.printString("You got 30 metal\n");
                                            break;
                                    }
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("emote", "use a random emote",
                            BasicInstructionFormat.R_FORMAT,
                            "000000 00000 00000 00000 00000 000011",// funct codes,
                            new SimulationCode() {
                                public void simulate(ProgramStatement statement) throws ProcessingException {
                                    String[] emotes = {"Default", "Floss", "Worm", "Ride the pony", "Take the L", "Electro shuffle"};
                                    Random rand = new Random();
                                    int randemote = rand.nextInt(emotes.length);
                                    SystemIO.printString("You just did the " + emotes[randemote] + " emote");
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("Launchpad $t1", "Fly in the air adds 32 to $t ",
                            BasicInstructionFormat.R_FORMAT,
                            "000000 fffff 00000 00000 00000 111111", //opcodes
                            new SimulationCode() {
                                public void simulate(ProgramStatement statement) throws ProcessingException {
                                    // gets the reg val
                                    int[] operands = statement.getOperands();
                                    int rd = operands[2];
                                    int regval = RegisterFile.getValue(rd);
                                     // adds 32 titles up
                                    RegisterFile.updateRegister(rd, regval +32);
                                    SystemIO.printString("You used the launch pad and are " + (regval+32)  + " tiles in the air" + "\n");
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("LootLama", "Gives you lots of loot and updates the registers",
                            BasicInstructionFormat.R_FORMAT,
                            "000000 00000 00000 fffff 00000 111100",
                            new SimulationCode() {
                                public void simulate(ProgramStatement statement) throws ProcessingException {
                                    Random rand = new Random();
                                    int wood = RegisterFile.getValue(15) + 500;
                                    RegisterFile.updateRegister(15, wood);
                                    int brick = RegisterFile.getValue(16) + 500;
                                    RegisterFile.updateRegister(16, brick);
                                    int metal = RegisterFile.getValue(17) + 500;
                                    RegisterFile.updateRegister(17, metal);
                                    SystemIO.printString("You got: 500 wood, 500 brick and 500 metal\n");

                                    RegisterFile.updateRegister(13, 40); //shells
                                    RegisterFile.updateRegister(19, 180); // small ammo
                                    RegisterFile.updateRegister(18, 100); // med ammo
                                    RegisterFile.updateRegister(20, 60);  // heavy ammo
                                    SystemIO.printString("You got: 40 shells, 180 light, 100 medium and 60 heavy ammo\n");
                                    for (int i = 0; i < 3; i++) {
                                        int healing = rand.nextInt(6);
                                        RegisterFile.updateRegister(9, healing); //$t1 healing type
                                        switch (healing) {
                                            case 0:
                                                SystemIO.printString("You got a 3 mini shields\n");
                                                RegisterFile.updateRegister(14, 3);
                                                break;
                                            case 1:
                                                SystemIO.printString("You got a 1 big shield\n");
                                                RegisterFile.updateRegister(22, 1);
                                                break;
                                            case 2:
                                                SystemIO.printString("You got a 1 medkit\n");
                                                RegisterFile.updateRegister(23, 1);
                                                break;
                                            case 3:
                                                SystemIO.printString("You got a 5 bandages\n");
                                                RegisterFile.updateRegister(24, 5);
                                                break;
                                            case 4:
                                                SystemIO.printString("You got a slurp juice\n");
                                                RegisterFile.updateRegister(25, 1);
                                                break;
                                            case 5:
                                                SystemIO.printString("You got a chug jug\n");
                                                RegisterFile.updateRegister(26, 1);
                                                break;
                                        }
                                    }
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("ApplyBush","Apply a bush disguise that increase stealth points aka register",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 101110",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    int stealthinc = 50;
                                    int stealth = RegisterFile.getValue(27); // $s11
                                    stealth += stealthinc;
                                    RegisterFile.updateRegister(27, stealth);
                                    SystemIO.printString("You have now applied the bush your stealth increased by: " + stealthinc);
                                }
                            }
                    )
            );

            instructionList.add(
                    new BasicInstruction("farmwood","farm a tree and get 50 wood added to your inventory",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 111110",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {

                                    int givewood = RegisterFile.getValue(15) + 50;
                                    RegisterFile.updateRegister(15, givewood);
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("farmbrick","farm stone and get 50 brick added to your inventory",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 111111",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {

                                    int givebrick = RegisterFile.getValue(16) + 50;
                                    RegisterFile.updateRegister(16, givebrick);
                                }
                            }
                    )
            );
            instructionList.add(
                    new BasicInstruction("farmmetal","farm a car and get 50 metal added to your inventory",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 011110",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    int givemetal = RegisterFile.getValue(17) + 50;
                                    RegisterFile.updateRegister(17, givemetal);
                                }
                            }
                    )
            );

            instructionList.add(
                    new BasicInstruction("build $t1, $t2","use 10 material from the register",
                            BasicInstructionFormat.R_FORMAT, "000000 sssss ttttt fffff 00000 101111",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    int[] op = statement.getOperands();

                                    int mat = op[0];
                                    int buildtype = op[1];

                                    int curr = RegisterFile.getValue(mat);

                                    if (curr < 10) {
                                        SystemIO.printString("Not enough material to build\n");
                                        return;
                                    }
                                    RegisterFile.updateRegister(mat, curr - 10);
                                    String[] typesOfStruct = {"wall", "stair", "floor", "cone"};

                                    SystemIO.printString(" Built a " + typesOfStruct[buildtype] + " Using $" + mat + "\n");
                                }
                            }
                    )
            );
            // $15 = wood, $16= brick, $17 = metal
            // use by calling build $t15, $0 (wood w)
            // use by calling build $t15, $1 (wood sta)
            // use by calling build $t15, $2 (wood flr)
            // use by calling build $t15, $3 (wood cne)
            instructionList.add(
                    new

                            BasicInstruction("land -100","choose where you would like to land and store it in $k0",
                            BasicInstructionFormat.I_FORMAT, "101000 00000 11101 ffffffffffffffff",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    int poi = statement.getOperands()[0];
                                    String[] pois = {
                                            "Pleasant park", " Loot Lake", "Anarchy Acres", "Tomato Town", "Wailing Woods", "Lonely Lodge",
                                            "Retail Row", "Dusty Depot", "Salty Springs", "Fatal Fields", "Moisty Mire", "Flush Factory"};
                                    if (poi < 0 || poi >= pois.length) {
                                        SystemIO.printString("Not a valid Poi\n");
                                        return;
                                    }
                                    RegisterFile.updateRegister(29, poi);
                                    SystemIO.printString("You landed at: " + pois[poi] + "\n");
                                }
                            }
                    )
            );
            // land 0 = PP
            // land 1 = LL
            // land 2 = AA
            // land 3 = TT
            // land 4 = WW
            // land 5 = LL
            // land 6 = RR
            // land 7 = DD
            // land 8 = SS
            // land 9 = FF
            // land 10 = MM
            instructionList.add(
                    new

                            BasicInstruction(
                            "startGame","Sets player stats",
                            BasicInstructionFormat.R_FORMAT, "000000 00000 00000 00000 00000 111010",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    RegisterFile.updateRegister(28, 100);
                                    RegisterFile.updateRegister(14, 0); // mini
                                    RegisterFile.updateRegister(22, 0); // big
                                    RegisterFile.updateRegister(23, 0); //med
                                    RegisterFile.updateRegister(24, 0); // band
                                    RegisterFile.updateRegister(25, 0); // slurp juice
                                    RegisterFile.updateRegister(26, 0); // chug
                                    SystemIO.printString("Match Started HP =100\n");
                                }
                            }
                    )
            );
            instructionList.add(
                    new

                            BasicInstruction(
                            "shoot -100","Shoot a player to break their shield or reduce their HP",
                            BasicInstructionFormat.I_FORMAT, "000011 00000 00000 ffffffffffffffff",
                            new SimulationCode() {
                                public void simulate (ProgramStatement statement) throws ProcessingException {
                                    int[] op = statement.getOperands();
                                    int dmg = op[0];

                                    int hp = RegisterFile.getValue(28);
                                    hp -= dmg;
                                    if (hp < 0) hp = 0;

                                    int bigshield = RegisterFile.getValue(22);
                                    int miniShield = RegisterFile.getValue(14);
                                    int shield = RegisterFile.getValue(30);
                                    if (bigshield > 0 && shield< 100) {
                                        SystemIO.printString("They drank a big shield\n");
                                        bigshield = bigshield - 1;
                                        RegisterFile.updateRegister(22, bigshield);
                                        shield = Math.min(shield +50, 100);
                                        RegisterFile.updateRegister(30,shield);
                                        return;
                                    } else if (miniShield > 0 && shield < 50) {
                                        SystemIO.printString("They drank a mini shield\n");
                                        miniShield = miniShield - 1;
                                        shield = Math.min(shield +25, 100);
                                        RegisterFile.updateRegister(14, miniShield);
                                    }
                                    int medkits = RegisterFile.getValue(23);
                                    if (medkits > 0 && hp < 100) {
                                        hp = hp + 100;
                                        if (hp > 100) hp = 100;
                                        medkits = medkits - 1;
                                        RegisterFile.updateRegister(23, medkits);
                                        SystemIO.printString("They used a medkit\n");
                                    }
                                    int bandage = RegisterFile.getValue(24);
                                    if (bandage > 0 && hp < 75) {
                                        hp = hp + 15;
                                        if (hp > 75) hp = 75;
                                        bandage = bandage - 1;
                                        RegisterFile.updateRegister(24, bandage);
                                        SystemIO.printString("They used a bandage\n");
                                    }

                                    int slurpJuice = RegisterFile.getValue(25);
                                    if (slurpJuice > 0 && hp < 200) {
                                        hp = hp + 75;
                                        if (hp > 200) hp = 200;
                                        slurpJuice = slurpJuice - 1;
                                        RegisterFile.updateRegister(25, slurpJuice);
                                        SystemIO.printString("They used a slurp Juice\n");
                                    }
                                    int Chugjug = RegisterFile.getValue(26);
                                    if (Chugjug > 0 && hp < 200) {
                                        hp = 200;
                                        if (hp > 200) hp = 200;
                                        Chugjug = Chugjug - 1;
                                        RegisterFile.updateRegister(26, Chugjug);
                                        SystemIO.printString("They used a Chug Jug\n");
                                    }
                                    RegisterFile.updateRegister(28, hp);
                                    SystemIO.printString("There current hp is: " + hp + "\n");

                                    if (hp <= 0) {
                                        RegisterFile.updateRegister(14, 0); // mini
                                        RegisterFile.updateRegister(22, 0); // big
                                        RegisterFile.updateRegister(23, 0); //med
                                        RegisterFile.updateRegister(24, 0); // band
                                        RegisterFile.updateRegister(25, 0); // slurp juice
                                        RegisterFile.updateRegister(26, 0); // chug
                                        SystemIO.printString("You Elimited Player... \n");

                                    }
                                }
                            }
                    )
            );
            // basic

            //addi
        instructionList.add(
                new BasicInstruction("shield $t1,imm",
                        "Drink Shield : Change the amount of ($t1) by an immediate value",
                        BasicInstructionFormat.I_FORMAT,
                        "001000 00000 ttttt iiiiiiiiiiiiiiii",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                int add1 = operands[0];
                                int add2 = operands[1] << 16 >> 16;
                                int curr= RegisterFile.getValue(add1);
                                int sum = curr + add2;
                                RegisterFile.updateRegister(add1, sum);
                                SystemIO.printString("Your shield is now "+ sum +  "\n");
                            }
                        }));
// normal add
        instructionList.add(
                new BasicInstruction("pickUp $t1,$t2,$t3",
                        "Pick up the material to: add $t2 plus $t3 to your total material",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 sssss ttttt fffff 00000 100000",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                int add1 = RegisterFile.getValue(operands[1]);
                                int add2 = RegisterFile.getValue(operands[2]);
                                int sum = add1 + add2;
                                if ((add1 >= 0 && add2 >= 0 && sum < 0)
                                        || (add1 < 0 && add2 < 0 && sum >= 0))
                                {
                                    throw new ProcessingException(statement,
                                            "arithmetic overflow", Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                                }
                                RegisterFile.updateRegister(operands[0], sum);
                            }
                        }));

        //subtract
        instructionList.add(
                new BasicInstruction("dropLoot $t1,$t2,$t3",
                        "Drop loot : subtract $t3 from $t2 and get your new inventory total in $t1",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 sssss ttttt fffff 00000 100010",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                int sub1 = RegisterFile.getValue(operands[1]);
                                int sub2 = RegisterFile.getValue(operands[2]);
                                int dif = sub1 - sub2;
                                // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                                if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                                {
                                    throw new ProcessingException(statement,
                                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                                }
                                RegisterFile.updateRegister(operands[0], dif);
                            }
                        }));

//label
        instructionList.add(
                new BasicInstruction("glide $t1, label",
                        "glide to statement at label's address if $t1 glider does not break",
                        BasicInstructionFormat.I_BRANCH_FORMAT,
                        "000100 fffff 00000 ssssssssssssssss",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();

                                if (RegisterFile.getValue(operands[0]) >= 5)
                                {
                                    Globals.instructionSet.processBranch(operands[1]);
                                }
                            }
                        }));
//mult
        instructionList.add(
                new BasicInstruction("VbuckGlitch $t1,$t2",
                        "Abuse the VBuck glitch and multiply your current vbucks with $t1 and $t2",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 fffff sssss 00000 00000 011000",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                long product = (long) RegisterFile.getValue(operands[0])
                                        * (long) RegisterFile.getValue(operands[1]);
                                // Register 33 is HIGH and 34 is LOW
                                RegisterFile.updateRegister(33, (int) (product >> 32));
                                RegisterFile.updateRegister(34, (int) ((product << 32) >> 32));
                            }
                        }));
// div
        instructionList.add(
                new BasicInstruction("splitMaterial $t1,$t2",
                        "Split the material with your teamates with $t1 by $t2",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 fffff sssss 00000 00000 011010",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                if (RegisterFile.getValue(operands[1]) == 0)
                                {
                                    return;
                                }
                                RegisterFile.updateRegister(33,
                                        RegisterFile.getValue(operands[0])
                                                % RegisterFile.getValue(operands[1]));
                                RegisterFile.updateRegister(34,
                                        RegisterFile.getValue(operands[0])
                                                / RegisterFile.getValue(operands[1]));
                            }
                        }));
        // and
        instructionList.add(
                new BasicInstruction("combineAmmo $t1,$t2,$t3",
                        "Combine your ammo from $t2 and $t3 keeping only the biggest one",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 sssss ttttt fffff 00000 100100",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                RegisterFile.updateRegister(operands[0],
                                        RegisterFile.getValue(operands[1])
                                                & RegisterFile.getValue(operands[2]));
                            }
                        }));
        // or
        instructionList.add(
                new BasicInstruction("stackLoot $t1,$t2,$t3",
                        "Stack Loot from your trio $t1 gets all loot in $t2 or $t3",
                        BasicInstructionFormat.R_FORMAT,
                        "000000 sssss ttttt fffff 00000 100101",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                RegisterFile.updateRegister(operands[0],
                                        RegisterFile.getValue(operands[1])
                                                | RegisterFile.getValue(operands[2]));
                            }
                        }));
        // lw
        instructionList.add(
                new BasicInstruction("loadLastLogin  $t1,-100($t2)",
                        "Loads the last time you logged in and set $t1 to the value saved",
                        BasicInstructionFormat.I_FORMAT,
                        "100011 sssss ttttt iiiiiiiiiiiiiii",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                try
                                {
                                    RegisterFile.updateRegister(operands[0],
                                            Globals.memory.getWord(
                                                    RegisterFile.getValue(operands[2]) + operands[1]));
                                }
                                catch (AddressErrorException e)
                                {
                                    throw new ProcessingException(statement, e);
                                }
                            }
                        }));
        //sw
        instructionList.add(
                new BasicInstruction("SaveInv $t1,-100($t2)",
                        "SaveInventory : Store contents of $t1 into your next match",
                        BasicInstructionFormat.I_FORMAT,
                        "101011 ttttt fffff ssssssssssssssss",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                try
                                {
                                    Globals.memory.setWord(
                                            RegisterFile.getValue(operands[2]) + operands[1],
                                            RegisterFile.getValue(operands[0]));
                                }
                                catch (AddressErrorException e)
                                {
                                    throw new ProcessingException(statement, e);
                                }
                            }
                        }));
        // beq
        instructionList.add(
                new BasicInstruction("checkHP $t1,$t2,label",
                        "checks if your HP comapre it to the max HP at label's address to see if $t1 and $t2 are equal",
                        BasicInstructionFormat.I_BRANCH_FORMAT,
                        "000100 fffff sssss tttttttttttttttt",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();

                                if (RegisterFile.getValue(operands[0])
                                        == RegisterFile.getValue(operands[1]))
                                {
                                    Globals.instructionSet.processBranch(operands[2]);
                                }
                            }
                        }));
        // bne
        instructionList.add(
                new BasicInstruction("Storm $t1,$t2,label",
                        "Alerts you if your health is not greater than or equal to the amount of storm damage taken $t1 vs $t2",
                        BasicInstructionFormat.I_BRANCH_FORMAT,
                        "000101 fffff sssss tttttttttttttttt",
                        new SimulationCode()
                        {
                            public void simulate(ProgramStatement statement) throws ProcessingException
                            {
                                int[] operands = statement.getOperands();
                                if (RegisterFile.getValue(operands[0])
                                        != RegisterFile.getValue(operands[1]))
                                {
                                    Globals.instructionSet.processBranch(operands[2]);
                                }
                            }
                        }));
        // J
        instructionList.add(
                new BasicInstruction("jumptarget",
                        "Jump inside the enemys box",
                        BasicInstructionFormat.J_FORMAT,
                        "000010 ffffffffffffffffffffffffff",
                        new SimulationCode() {
                            public void simulate(ProgramStatement statement) throws ProcessingException {
                                int[] operands = statement.getOperands();
                                Globals.instructionSet.processJump(
                                        ((RegisterFile.getProgramCounter() & 0xF0000000)
                                                | (operands[0] << 2)));

                            }
                        }));
                        // jr
            instructionList.add(
                    new BasicInstruction("jumpInBoxNRetreat $t1",
                            "Jump into the enemeys box and: Jump back whose address is in $t1",
                            BasicInstructionFormat.R_FORMAT,
                            "000000 fffff 00000 00000 00000 001000",
                            new SimulationCode() {
                                public void simulate(ProgramStatement statement) throws ProcessingException {
                                    int[] operands = statement.getOperands();
                                    Globals.instructionSet.processJump(RegisterFile.getValue(operands[0]));
                                }
                            }));
    }
}
















