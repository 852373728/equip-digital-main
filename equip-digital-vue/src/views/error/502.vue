<template>
  <div className="wscn-http502-container">
    <div className="wscn-http502">
      <div className="bullshit">
        <div className="bullshit__oops">OOPS!</div>
        <div className="bullshit__headline">502 Bad Gateway</div>
        <!--        <div class="bullshit__headline">{{ message }}</div>-->
        <div className="bullshit__info">
          请尝试刷新页面、清除缓存和
          <br/>
          cookie、检查网络连接或其他方式
        </div>
        <a href="" className="bullshit__return-home">返回首页</a>
      </div>
      <div className="pic-502">
        <img className="pic-502__parent" src="@/assets/502_images/502.png" alt="502"/>
        <div className="child">
          <img className="pic-502__child left" src="@/assets/502_images/502_cloud.png" alt="502"/>
          <img className="pic-502__child mid" src="@/assets/502_images/502_cloud.png" alt="502"/>
          <img className="pic-502__child right" src="@/assets/502_images/502_cloud.png" alt="502"/>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {computed} from 'vue'

// const message = computed(() => {
//   return 'The webmaster said that you can not enter this page...'
// })
</script>

<style lang="scss" scoped>
.wscn-http502-container {
  position: absolute;
  left: 50%;
  top: 40%;
  transform: translate(-50%, -50%);
}

.wscn-http502 {
  position: relative;
  padding: 0 50px;
  width: 1200px;

  .pic-502 {
    display: inline-block;
    vertical-align: middle;
    position: relative;
    width: 600px;
    text-align: left;
    height: 350px;
    margin-top: 50px;

    .child {
      position: absolute;
      width: 100%;
      height: 100%;
      left: 0;
      top: 0;
      overflow: hidden;
    }

    &__parent {
      margin-top: -50px;
      margin-left: 100px;
      height: 100%;
    }

    &__child {
      position: absolute;

      &.left {
        left: 220px;
        top: 17px;
        width: 80px;
        opacity: 0;
        animation-name: cloudLeft;
        animation-duration: 2s;
        animation-timing-function: linear;
        animation-delay: 1s;
        animation-fill-mode: forwards;
      }

      &.mid {
        left: 420px;
        top: 10px;
        width: 46px;
        opacity: 0;
        animation-name: cloudMid;
        animation-duration: 2s;
        animation-timing-function: linear;
        animation-delay: 1.2s;
        animation-fill-mode: forwards;
      }

      &.right {
        left: 500px;
        top: 100px;
        width: 62px;
        opacity: 0;
        animation-name: cloudRight;
        animation-duration: 2s;
        animation-timing-function: linear;
        animation-delay: 1s;
        animation-fill-mode: forwards;
      }

      @keyframes cloudLeft {
        0% {
          left: 220px;
          top: 17px;
          opacity: 0;
        }
        20% {
          left: 188px;
          top: 33px;
          opacity: 1;
        }
        80% {
          left: 92px;
          top: 81px;
          opacity: 1;
        }
        100% {
          left: 60px;
          top: 97px;
          opacity: 0;
        }
      }
      @keyframes cloudMid {
        0% {
          left: 420px;
          top: 10px;
          opacity: 0;
        }
        20% {
          left: 360px;
          top: 40px;
          opacity: 1;
        }
        70% {
          left: 180px;
          top: 130px;
          opacity: 1;
        }
        100% {
          left: 120px;
          top: 160px;
          opacity: 0;
        }
      }
      @keyframes cloudRight {
        0% {
          left: 500px;
          top: 100px;
          opacity: 0;
        }
        20% {
          left: 460px;
          top: 120px;
          opacity: 1;
        }
        80% {
          left: 340px;
          top: 180px;
          opacity: 1;
        }
        100% {
          left: 300px;
          top: 200px;
          opacity: 0;
        }
      }
    }
  }

  .bullshit {
    overflow: hidden;
    display: inline-block;
    vertical-align: middle;
    position: relative;
    padding: 30px 0;
    margin-left: 250px;
    width: 250px;

    &__oops {
      margin-bottom: 30px;
      opacity: 0;
      line-height: 40px;
      font-weight: bold;
      font-size: 46px;
      color: #ff5a5a;
      animation-name: slideUp;
      animation-duration: 0.5s;
      animation-fill-mode: forwards;
    }

    &__headline {
      margin-bottom: 20px;
      opacity: 0;
      line-height: 24px;
      font-weight: bold;
      font-size: 26px;
      color: #222;
      animation-name: slideUp;
      animation-duration: 0.5s;
      animation-delay: 0.1s;
      animation-fill-mode: forwards;
    }

    &__info {
      margin-bottom: 30px;
      opacity: 0;
      line-height: 21px;
      font-size: 16px;
      color: grey;
      animation-name: slideUp;
      animation-duration: 0.5s;
      animation-delay: 0.2s;
      animation-fill-mode: forwards;
    }

    &__return-home {
      display: block;
      float: left;
      border-radius: 5px;
      width: 110px;
      height: 36px;
      background: #d04541;
      opacity: 0;
      cursor: pointer;
      line-height: 36px;
      text-align: center;
      font-size: 14px;
      color: #fff;
      animation-name: slideUp;
      animation-duration: 0.5s;
      animation-delay: 0.3s;
      animation-fill-mode: forwards;
    }

    @keyframes slideUp {
      0% {
        opacity: 0;
        transform: translateY(60px);
      }
      100% {
        opacity: 1;
        transform: translateY(0);
      }
    }
  }
}
</style>
