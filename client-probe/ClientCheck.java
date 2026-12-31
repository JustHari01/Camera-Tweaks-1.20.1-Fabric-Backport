package probe;
public class ClientCheck implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){
  int errors=0;
  for(String name:new String[]{"net.minecraft.client.render.BackgroundRenderer","net.minecraft.client.render.Camera","net.minecraft.client.MinecraftClient","net.minecraft.entity.Entity","net.minecraft.client.render.item.HeldItemRenderer","net.minecraft.client.Keyboard","net.minecraft.client.render.LightmapTextureManager","net.minecraft.client.Mouse","net.minecraft.client.network.ClientPlayNetworkHandler","net.minecraft.client.render.GameRenderer","dev.isxander.yacl3.gui.OptionListWidget","dev.isxander.yacl3.gui.OptionListWidget$GroupSeparatorEntry","dev.isxander.yacl3.gui.YACLScreen","cameratweaks.Main","cameratweaks.config.Config"}){
   try{Class.forName(name,false,getClass().getClassLoader());}catch(Throwable e){errors++;e.printStackTrace();}
  }
  try {
   cameratweaks.Zoom.start();
   cameratweaks.Zoom.tick();
   if(cameratweaks.Zoom.currZoom!=3f)throw new AssertionError("zoom in");
   cameratweaks.Zoom.stop();
   cameratweaks.Zoom.tick();
   if(cameratweaks.Zoom.currZoom!=2f)throw new AssertionError("zoom out");
   var handler=cameratweaks.config.Config.HANDLER;
   handler.load();
   if(handler.instance().thirdPersons.size()!=2)throw new AssertionError("defaults");
   handler.instance().disableFog=true;
   handler.save();
   handler.instance().disableFog=false;
   handler.load();
   if(!handler.instance().disableFog)throw new AssertionError("config reload");
   handler.instance().disableFog=false;
   handler.save();
   System.out.println("PASS zoom and config reload");
  }catch(Throwable e){errors++;e.printStackTrace();}
  if(errors==0)System.out.println("PASS client mixin transforms");
  System.exit(errors);
 }
}

