const root=document.querySelector('#app');
if(location.pathname.startsWith('/demos/'))document.querySelector('#back').hidden=false;
const services=[
 ['Oil change','Oil filter',350,850],
 ['Brake inspection','Brake cleaner',450,180],
 ['Air filter replacement','Air filter',250,650],
 ['Battery replacement','12 V battery',300,3600]
];
const phases=['Pending','Ongoing','Completed'];
const money=n=>'₱'+n.toLocaleString('en-PH');
let jobs,stock,active,tab;
function reset(){
 jobs=[['Toyota Vios','JG-104',0,[0,1]],['Honda City','JG-105',1,[2]],['Ford Ranger','JG-106',2,[3]]].map(([car,id,stage,items])=>({car,id,stage,items}));
 stock=[6,4,3,1];active=0;tab='services';render();
}
function render(){
 const j=jobs[active],locked=j.stage>0;
 const sum=i=>j.items.reduce((v,k)=>v+services[k][i],0);
 const row=(name,val)=>`<div class="row"><span>${name}</span><span>${val}</span></div>`;
 const count=j.items.length;
 const pressed=v=>'aria-pressed="'+v+'"';
 root.innerHTML=`<div class="intro"><div class="kicker">Workshop &nbsp; / &nbsp; Service desk</div><h1>Repair orders</h1><p>Choose a vehicle, adjust its estimate and follow the repair through completion.</p></div>
 <div class="grid jobs">${jobs.map((job,i)=>`<button data-job="${i}" ${pressed(i===active)}><small>${job.id}</small><strong>${job.car}</strong><span>${phases[job.stage]}</span></button>`).join('')}</div>
 <div class="cols"><section class="panel">
 <div class="tabs"><button data-tab="services" ${pressed(tab==='services')}>Services</button><button data-tab="parts" ${pressed(tab==='parts')}>Parts inventory</button></div>
 ${tab==='services'?`<p class="note">${locked?'Services are locked once the repair starts.':'Select the work to include in this estimate.'}</p>
 ${services.map(([name,part,labour,cost],i)=>`<label class="line"><input type="checkbox" data-item="${i}" ${j.items.includes(i)?'checked':''} ${locked||!stock[i]?'disabled':''}><span><strong>${name}</strong><span class="muted">${part} · ${money(cost)} + ${money(labour)} labor</span></span><b>${money(cost+labour)}</b></label>`).join('')}`:
 `<p class="note">Starting a repair deducts one part per selected service.</p>${services.map(([name,part],i)=>`<div class="line"><span>0${i+1}</span><span><strong>${part}</strong><span class="muted">${name}</span></span><b>${stock[i]} in stock</b></div>`).join('')}`}
 </section>
 <aside class="panel receipt" aria-live="polite"><div class="row"><h2>${j.id}</h2><span class="pill">${phases[j.stage]}</span></div>
 <div class="track">${phases.map((p,i)=>`<span class="${i<=j.stage?'done':''}">${p}</span>`).join('')}</div>
 <div class="data">${row('Vehicle',j.car)+row('Services',count)+row('Labor',money(sum(2)))+row('Parts',money(sum(3)))}</div><div class="split"></div>
 <div class="row sum"><strong>${j.stage===2?'Total':'Estimate'}</strong><b id="amount">${money(sum(2)+sum(3))}</b></div>
 ${j.stage===2?`<div class="notice">Repair completed. The final amount includes all parts and labor.</div><button class="wide" data-next>View next order →</button>`:`<button class="primary" data-advance ${count?'':'disabled'}>${locked?'Complete repair':'Start repair'} →</button><p class="note">${locked?'Parts deducted. Check the inventory to see what remains.':count?'Starting locks the estimate and updates stock.':'Choose at least one service.'}</p>`}
 </aside></div>`;
}
root.addEventListener('change',e=>{
 const el=e.target,j=jobs[active],id=+el.dataset.item;
 if(j.stage||!stock[id])return;
 j.items=el.checked?[...j.items,id]:j.items.filter(i=>i!==id);
 render();root.querySelector('[data-item="'+id+'"]').focus({preventScroll:true});
});
root.addEventListener('click',e=>{
 const b=e.target.closest('button');if(!b)return;
 const d=b.dataset,j=jobs[active];
 if(d.job!=null||d.next!=null){active=d.next!=null?(active+1)%jobs.length:+d.job;tab='services'}
 if(d.tab)tab=d.tab;
 if(d.advance!=null&&j.stage<2&&j.items.length){
  if(!j.stage){if(j.items.some(i=>stock[i]<1))return;j.items.forEach(i=>stock[i]--)}
  j.stage++;
 }
 render();
 if(d.tab)root.querySelector('[data-tab="'+tab+'"]').focus({preventScroll:true});
 if(d.job!=null)root.querySelector('[data-job="'+active+'"]').focus({preventScroll:true});
 if(d.advance!=null)root.querySelector('[data-advance],[data-next]').focus({preventScroll:true});
 if(d.next!=null)window.scrollTo(0,0);
});
document.querySelector('#reset').onclick=reset;reset();
