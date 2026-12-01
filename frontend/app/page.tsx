'use client';
import { useEffect, useState } from 'react';

const API = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api';
type Incident = {id:string;title:string;service:string;severity:string;status:string;owner:string;createdAt:string;description:string};
type Diagnostic = {key:string;description:string};

export default function Home() {
  const [incidents,setIncidents] = useState<Incident[]>([]);
  const [summary,setSummary] = useState<Record<string,number>>({});
  const [diagnostics,setDiagnostics] = useState<Diagnostic[]>([]);
  const [result,setResult] = useState<any>(null);
  const [error,setError] = useState('');
  const [loading,setLoading] = useState(false);

  async function refresh() {
    try {
      const [i,s,d] = await Promise.all([
        fetch(`${API}/incidents`,{cache:'no-store'}), fetch(`${API}/dashboard/summary`,{cache:'no-store'}),
        fetch(`${API}/diagnostics`,{cache:'no-store'})
      ]);
      if(!i.ok || !s.ok || !d.ok) throw new Error('API unavailable. Start the backend and database.');
      setIncidents(await i.json()); setSummary(await s.json()); setDiagnostics(await d.json()); setError('');
    } catch(e:any) { setError(e.message || 'Unable to connect to API'); }
  }
  useEffect(()=>{refresh(); const t=setInterval(refresh,15000); return ()=>clearInterval(t);},[]);

  async function runDiagnostic(key:string) {
    setLoading(true); setResult(null);
    try { const r=await fetch(`${API}/diagnostics/${key}/run`,{method:'POST'}); const data=await r.json(); if(!r.ok) throw new Error(data.error); setResult(data); }
    catch(e:any){setError(e.message);}
    finally{setLoading(false);}
  }
  async function createDemoIncident() {
    setLoading(true);
    try {
      const r=await fetch(`${API}/incidents`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({
        title:'Synthetic payment processing alert',service:'payment-api',severity:'P2',
        description:'Demo incident created from the operations console. Investigate failed payment records and application logs.',
        owner:'operations'
      })});
      if(!r.ok) throw new Error('Could not create incident');
      await refresh();
    } catch(e:any){setError(e.message);}
    finally{setLoading(false);}
  }
  const open = incidents.filter(i=>i.status!=='RESOLVED').length;
  return <main className="shell">
    <aside className="sidebar">
      <div className="brand"><span className="brand-mark">◈</span><span>PRODWATCH<span className="brand-x"> X</span><small>OPERATIONS INTELLIGENCE</small></span></div>
      <div className="nav-label">WORKSPACE</div>
      <a className="nav active">▦　Overview</a><a className="nav">◉　Incidents</a><a className="nav">⌘　SQL diagnostics</a><a className="nav">▤　Runbooks</a><a className="nav">◷　Audit trail</a>
      <div className="sidebar-bottom"><span className="pulse"></span> LOCAL ENVIRONMENT <small>Portfolio demo · synthetic data</small></div>
    </aside>
    <section className="main">
      <header className="topbar"><div><div className="eyebrow">OPERATIONS / OVERVIEW</div><h1>Command centre</h1><p>Production health, incident response and database diagnostics.</p></div><div className="top-actions"><span className="env"><i/> SYSTEM ONLINE*</span><button onClick={refresh} className="ghost">↻ Refresh</button><button onClick={createDemoIncident} disabled={loading} className="primary">＋ New incident</button></div></header>
      {error && <div className="alert">⚠ {error} <button onClick={()=>setError('')}>Dismiss</button></div>}
      <div className="notice">DEMO ENVIRONMENT <span>All payment and customer references are synthetic. No real financial data is used.</span></div>
      <div className="section-head"><div><h2>Operational snapshot</h2><p>Live values from the local API</p></div><span className="updated">AUTO-REFRESH · 15 SEC</span></div>
      <div className="metrics">
        <Metric label="TOTAL INCIDENTS" value={summary.totalIncidents ?? '—'} icon="▤" tone="blue"/>
        <Metric label="OPEN INCIDENTS" value={summary.openIncidents ?? open} icon="◉" tone="amber"/>
        <Metric label="CRITICAL · P1" value={summary.criticalIncidents ?? '—'} icon="⬡" tone="red"/>
        <Metric label="IN PROGRESS" value={summary.inProgressIncidents ?? '—'} icon="◷" tone="violet"/>
      </div>
      <div className="grid">
        <section className="panel incidents"><div className="panel-head"><div><h3>Incident queue</h3><p>Prioritized operational work</p></div><span className="count">{incidents.length} RECORDS</span></div>
          <div className="table-wrap"><table><thead><tr><th>INCIDENT</th><th>SERVICE</th><th>SEVERITY</th><th>STATUS</th><th>OWNER</th></tr></thead><tbody>
          {incidents.length===0?<tr><td colSpan={5} className="empty">No incidents yet. Create a demo incident to get started.</td></tr>:incidents.map(i=><tr key={i.id}><td><b>{i.title}</b><small>{i.id.slice(0,8)} · {new Date(i.createdAt).toLocaleString()}</small></td><td>{i.service}</td><td><span className={`severity ${i.severity.toLowerCase()}`}>{i.severity}</span></td><td><span className={`status ${i.status.toLowerCase()}`}>{i.status.replace('_',' ')}</span></td><td>{i.owner}</td></tr>)}
          </tbody></table></div>
        </section>
        <section className="panel diagnostics"><div className="panel-head"><div><h3>SQL diagnostics</h3><p>Allowlisted read-only checks</p></div><span className="safe">SAFE MODE</span></div>
          <div className="diag-list">{diagnostics.map(d=><div className="diag" key={d.key}><div><b>{d.key.replaceAll('-',' ')}</b><small>{d.description}</small></div><button disabled={loading} onClick={()=>runDiagnostic(d.key)}>Run ↗</button></div>)}</div>
          {result && <div className="result"><div className="result-head"><b>{result.key}</b><span>{result.rowCount} rows</span></div><pre>{JSON.stringify(result.rows,null,2)}</pre></div>}
        </section>
      </div>
      <section className="panel lower"><div className="panel-head"><div><h3>Operational runbooks</h3><p>Guided, human-controlled investigation procedures</p></div><span className="count">REFERENCE LIBRARY</span></div>
        <div className="runbooks"><Runbook id="RB-001" title="Payment API elevated failure rate" tag="P1" detail="Validate alert → inspect health and logs → run failed-payment check → escalate."/><Runbook id="RB-002" title="Duplicate transaction reference" tag="P2" detail="Confirm references → run duplicate check → verify idempotency → escalate correction."/><Runbook id="RB-003" title="Database connection saturation" tag="P2" detail="Check health → inspect pool metrics → correlate errors → engage database owner."/></div>
      </section>
      <footer>PRODWATCH X <span>ENGINEERING PORTFOLIO BUILD · BUILT FOR OBSERVABILITY & RELIABILITY</span></footer>
    </section>
  </main>;
}
function Metric({label,value,icon,tone}:{label:string;value:any;icon:string;tone:string}) {
  return <div className="metric"><div className={`metric-icon ${tone}`}>{icon}</div><div><span>{label}</span><strong>{value}</strong><small>Current environment</small></div></div>;
}
function Runbook({id,title,tag,detail}:{id:string;title:string;tag:string;detail:string}) {
  return <div className="runbook"><div className="runbook-top"><span>{id}</span><b className={`severity ${tag.toLowerCase()}`}>{tag}</b></div><h4>{title}</h4><p>{detail}</p></div>;
}
