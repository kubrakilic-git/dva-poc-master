const { defineConfig } = require('@vue/cli-service')

module.exports = defineConfig({
  transpileDependencies: true,
  devServer: {
    port: 8081,
    proxy: {
      '/dva-backend': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
