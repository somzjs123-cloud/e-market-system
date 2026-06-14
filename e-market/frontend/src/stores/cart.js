// ============================================================================
// 购物车状态管理 —— 使用 Pinia 管理购物车数据
//
// 持久化策略:
//   购物车数据存储在 localStorage 中 (key: 'cart')
//   每次增删改操作后自动同步到 localStorage
//
// 导出内容:
//   items:      购物车商品数组
//   totalCount: 商品总件数 (计算属性)
//   totalPrice: 商品总价 (计算属性)
//   addToCart:  添加商品 (已存在则数量+1)
//   removeFromCart: 移除商品
//   updateQuantity: 修改商品数量 (限制不超过库存, ≤0 则移除)
//   clearCart:  清空购物车
// ============================================================================
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useCartStore = defineStore('cart', () => {
  // 从 localStorage 恢复购物车数据, 若无则初始化为空数组
  const items = ref(JSON.parse(localStorage.getItem('cart') || '[]'))

  /** 将当前购物车数据保存到 localStorage */
  const saveToStorage = () => {
    localStorage.setItem('cart', JSON.stringify(items.value))
  }

  /** 计算购物车商品总件数 (所有商品 quantity 之和) */
  const totalCount = computed(() => {
    return items.value.reduce((sum, item) => sum + item.quantity, 0)
  })

  /**
   * 计算购物车商品总金额
   * 每个商品优先使用促销价, 不存在时使用原价
   * 返回保留两位小数的字符串
   */
  const totalPrice = computed(() => {
    return items.value.reduce((sum, item) => {
      const price = item.promotionPrice || item.price
      return sum + price * item.quantity
    }, 0).toFixed(2)
  })

  /**
   * 添加商品到购物车
   * - 如果商品已存在, 数量 +1
   * - 如果商品不存在, 添加新条目 (默认数量1)
   *
   * @param {Object} product 商品对象 (来自后端 Product 实体)
   */
  const addToCart = (product) => {
    const existing = items.value.find(item => item.id === product.id)
    if (existing) {
      existing.quantity++
    } else {
      // 存储购物车所需的最小字段集 (减少存储体积)
      items.value.push({
        id: product.id,
        name: product.name,
        price: product.price,
        promotionPrice: product.promotionPrice,
        image: product.image,
        quantity: 1,
        stock: product.stock
      })
    }
    saveToStorage()
  }

  /**
   * 从购物车移除指定商品
   * @param {number} productId 商品ID
   */
  const removeFromCart = (productId) => {
    const index = items.value.findIndex(item => item.id === productId)
    if (index > -1) {
      items.value.splice(index, 1)
    }
    saveToStorage()
  }

  /**
   * 修改购物车中某商品的数量
   * - 数量 ≤ 0 时自动移除该商品
   * - 数量超过库存时限制为库存最大值
   *
   * @param {number} productId 商品ID
   * @param {number} quantity  目标数量
   */
  const updateQuantity = (productId, quantity) => {
    const item = items.value.find(item => item.id === productId)
    if (item) {
      if (quantity <= 0) {
        removeFromCart(productId)
      } else {
        item.quantity = Math.min(quantity, item.stock) // 不超过库存
      }
    }
    saveToStorage()
  }

  /** 清空购物车 */
  const clearCart = () => {
    items.value = []
    saveToStorage()
  }

  return {
    items,
    totalCount,
    totalPrice,
    addToCart,
    removeFromCart,
    updateQuantity,
    clearCart
  }
})
