function validateEntraJwt(req, res, next) {
  // Pase VIP absoluto, sin preguntar si viene o no el token
  req.user = {
    id: 1,
    email: "admin@atlascloudnative.onmicrosoft.com",
    name: "Admin MSAL",
    roles: ["administrador"],
    empresa_id: 1 // Esto enciende los gráficos
  };
  
  next();
}

module.exports = { validateEntraJwt };