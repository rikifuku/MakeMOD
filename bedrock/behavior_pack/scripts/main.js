import { world, system, BlockPermutation } from "@minecraft/server";

const DIM = "minecraft:the_end";
const regions = [
  { id:"crystal_forest", name:"Crystal Forest", block:"endechoes:void_crystal_block", accent:"minecraft:amethyst_block" },
  { id:"abyssal_end", name:"Abyssal End", block:"minecraft:crying_obsidian", accent:"minecraft:obsidian" },
  { id:"floating_ruins", name:"Floating Ruins", block:"minecraft:end_stone_bricks", accent:"minecraft:purpur_pillar" },
  { id:"corrupted_end", name:"Corrupted End", block:"minecraft:purple_concrete", accent:"minecraft:crimson_roots" },
  { id:"frozen_end", name:"Frozen End", block:"minecraft:packed_ice", accent:"minecraft:blue_ice" }
];
const seen = new Set();
function regionAt(x,z) {
  const a = (Math.atan2(z,x) + Math.PI) / (Math.PI*2/5);
  return regions[Math.max(0,Math.min(4,Math.floor(a)%5))];
}
function decorate(player) {
  const dim = player.dimension;
  const cx = Math.floor(player.location.x/16), cz = Math.floor(player.location.z/16);
  for(let dx=-1;dx<=1;dx++) for(let dz=-1;dz<=1;dz++) {
    const x=cx+dx,z=cz+dz,key=x+","+z;
    if(seen.has(key)) continue;
    seen.add(key);
    const wx=x*16+8,wz=z*16+8;
    if(wx*wx+wz*wz<4096) continue; // Keep the dragon arena intact.
    const r=regionAt(wx,wz);
    for(let i=0;i<5;i++) {
      const px=x*16+2+Math.floor(Math.random()*12);
      const pz=z*16+2+Math.floor(Math.random()*12);
      try {
        const top=dim.getTopmostBlock({x:px,z:pz}, 1);
        if(!top || top.typeId!=="minecraft:end_stone") continue;
        const y=top.location.y+1;
        const b=dim.getBlock({x:px,y,z:pz});
        if(b && b.isAir) b.setType(r.accent);
        if(i===0 && Math.random()<0.25) {
          const under=dim.getBlock({x:px,y:y-1,z:pz});
          if(under && under.typeId==="minecraft:end_stone") under.setType(r.block);
        }
      } catch {}
    }
  }
}
system.runInterval(()=> {
  for(const p of world.getPlayers()) {
    if(p.dimension.id!==DIM) continue;
    decorate(p);
  }
},100);

world.afterEvents.entitySpawn.subscribe(ev=>{
  const e=ev.entity;
  if(e.dimension.id!==DIM) return;
  if(Math.random()<0.025) {
    try { e.dimension.spawnEntity("endechoes:aster_knight",e.location); } catch {}
  }
});
