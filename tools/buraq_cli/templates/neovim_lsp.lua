-- Buraq + Quds LSP integration for Neovim
vim.filetype.add({ extension = { quds = 'quds' } })
vim.api.nvim_create_autocmd('FileType', {
  pattern = 'quds',
  callback = function(args)
    vim.lsp.start({
      name = 'quds-lsp',
      cmd = { 'quds', 'lsp' },
      root_dir = vim.fs.root(args.buf, { 'quds.toml', '.git' }),
    })
  end,
})
