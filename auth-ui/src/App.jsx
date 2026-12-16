import { useState } from 'react';

const API_BASE = (import.meta.env.VITE_API_BASE_URL || '').replace(/\/$/, '');

function BrandMark() {
  return <a className="brand" href="#home" aria-label="Otragh home">
    <span className="brand-mark" aria-hidden="true"><span /></span>
    <span>otragh<span className="brand-period">.</span></span>
  </a>;
}

function App() {
  const [mode, setMode] = useState('login');
  const [showPassword, setShowPassword] = useState(false);
  const [pending, setPending] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(false);
  const [password, setPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');

  const switchMode = (next) => {
    setMode(next);
    setError('');
    setSuccess(false);
  };

  async function handleSignup(event) {
    event.preventDefault();
    setError('');
    const form = event.currentTarget;
    if (password !== confirmPassword) {
      setError('Those passwords don’t match. Please try again.');
      return;
    }
    const data = new FormData(form);
    const phoneNumber = String(data.get('phoneNumber')).trim();
    if (!/^(?:09|\+989)\d{9}$/.test(phoneNumber)) {
      setError('Enter an Iranian mobile number, such as 09123456789.');
      return;
    }

    setPending(true);
    try {
      const response = await fetch(`${API_BASE}/public/api/v1/user`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
        body: JSON.stringify({
          firstName: String(data.get('firstName')).trim(),
          lastName: String(data.get('lastName')).trim(),
          username: String(data.get('username')).trim(),
          password,
          email: String(data.get('email')).trim() || null,
          phoneNumber,
        }),
      });
      if (!response.ok) {
        const detail = await response.text();
        throw new Error(detail || `Account creation failed (${response.status}).`);
      }
      setSuccess(true);
      form.reset();
      setPassword('');
      setConfirmPassword('');
    } catch (requestError) {
      setError(requestError.message || 'We couldn’t create your account. Please try again.');
    } finally {
      setPending(false);
    }
  }

  return <main className="page-shell">
    <header className="topbar"><BrandMark /><span className="topbar-note">A calmer way to get things done</span></header>
    <section className="auth-layout" aria-label="Account access">
      <aside className="intro-panel">
        <div className="intro-copy">
          <span className="eyebrow"><span className="eyebrow-dot" /> YOUR SPACE, IN GOOD HANDS</span>
          <h1>Make room<br />for <em>what matters.</em></h1>
          <p>One thoughtful place to bring your plans together and keep moving forward.</p>
        </div>
        <div className="trust-note"><span className="mini-shield" aria-hidden="true">✓</span><span>A thoughtful place.<br /><strong>For the work ahead.</strong></span></div>
        <div className="orbit-art" aria-hidden="true">
          <div className="orbit orbit-one" /><div className="orbit orbit-two" />
          <div className="orbit-core"><span className="core-spark">✳</span><span className="core-label">OTRAGH<br /><b>YOUR SPACE</b></span></div>
          <span className="orbit-dot dot-a" /><span className="orbit-dot dot-b" /><span className="orbit-dot dot-c" />
        </div>
        <span className="panel-index">01 <i /> A PLACE TO BEGIN</span>
      </aside>

      <section className="form-panel">
        <div className="form-inner">
          <div className="form-heading">
            <span className="mobile-kicker">WELCOME TO OTRAGH</span>
            <h2>{mode === 'login' ? 'Welcome back' : 'Create your account'}</h2>
            <p>{mode === 'login' ? 'Sign in to pick up where you left off.' : 'A few details, then you’re ready to go.'}</p>
          </div>

          <div className="mode-switch" aria-label="Choose an account action">
            <button type="button" aria-pressed={mode === 'login'} className={mode === 'login' ? 'selected' : ''} onClick={() => switchMode('login')}>Sign in</button>
            <button type="button" aria-pressed={mode === 'signup'} className={mode === 'signup' ? 'selected' : ''} onClick={() => switchMode('signup')}>Create account</button>
          </div>

          {success && <div className="notice success" role="status"><span aria-hidden="true">✓</span><div><strong>You’re all set.</strong><br />Your account has been created. Sign in to continue.</div><button type="button" aria-label="Dismiss message" onClick={() => setSuccess(false)}>×</button></div>}
          {error && <div className="notice error" role="alert"><span aria-hidden="true">!</span><p>{error}</p><button type="button" aria-label="Dismiss message" onClick={() => setError('')}>×</button></div>}

          {mode === 'login' ? <form className="auth-form" action={`${API_BASE}/login`} method="post">
            <label htmlFor="login-username">Username</label>
            <input id="login-username" name="username" autoComplete="username" placeholder="Your username" required minLength="3" maxLength="64" />
            <div className="label-row"><label htmlFor="login-password">Password</label></div>
            <div className="password-wrap"><input id="login-password" name="password" type={showPassword ? 'text' : 'password'} autoComplete="current-password" placeholder="Your password" required /><button className="password-toggle" type="button" onClick={() => setShowPassword(!showPassword)} aria-label={showPassword ? 'Hide password' : 'Show password'}>{showPassword ? 'Hide' : 'Show'}</button></div>
            <button className="submit-button" type="submit">Sign in <span aria-hidden="true">↗</span></button>
          </form> : <form className="auth-form" onSubmit={handleSignup}>
            <div className="name-row"><div><label htmlFor="first-name">First name</label><input id="first-name" name="firstName" autoComplete="given-name" placeholder="First name" required maxLength="255" /></div><div><label htmlFor="last-name">Last name</label><input id="last-name" name="lastName" autoComplete="family-name" placeholder="Last name" required maxLength="255" /></div></div>
            <label htmlFor="signup-username">Username</label><input id="signup-username" name="username" autoComplete="username" placeholder="Choose a username" required minLength="3" maxLength="64" pattern="[A-Za-z0-9._-]+" title="Use letters, numbers, dots, underscores or hyphens." />
            <label htmlFor="email">Email <span className="optional">OPTIONAL</span></label><input id="email" name="email" type="email" autoComplete="email" placeholder="you@example.com" maxLength="255" />
            <label htmlFor="phone">Mobile number</label><input id="phone" name="phoneNumber" type="tel" autoComplete="tel" placeholder="09123456789" inputMode="tel" required pattern="(?:09|\+989)\d{9}" title="Use 09 followed by 9 digits, or +989 followed by 9 digits." />
            <label htmlFor="signup-password">Password</label><div className="password-wrap"><input id="signup-password" name="password" type={showPassword ? 'text' : 'password'} autoComplete="new-password" placeholder="Create a password" required value={password} onChange={(e) => setPassword(e.target.value)} minLength="8" /><button className="password-toggle" type="button" onClick={() => setShowPassword(!showPassword)} aria-label={showPassword ? 'Hide password' : 'Show password'}>{showPassword ? 'Hide' : 'Show'}</button></div>
            <label htmlFor="confirm-password">Confirm password</label><input id="confirm-password" type={showPassword ? 'text' : 'password'} autoComplete="new-password" placeholder="Enter it once more" required value={confirmPassword} onChange={(e) => setConfirmPassword(e.target.value)} minLength="8" />
            <button className="submit-button" type="submit" disabled={pending}>{pending ? <><span className="spinner" /> Creating account…</> : <>Create account <span aria-hidden="true">↗</span></>}</button>
          </form>}
          <p className="form-footnote">{mode === 'login' ? <>New to Otragh? <button type="button" onClick={() => switchMode('signup')}>Create an account</button></> : <>Already have an account? <button type="button" onClick={() => switchMode('login')}>Sign in</button></>}</p>
        </div>
      </section>
    </section>
    <footer className="page-footer"><span>© 2026 Otragh</span><span>Thoughtful tools for everyday life</span><span>Welcome to your space</span></footer>
  </main>;
}

export default App;
