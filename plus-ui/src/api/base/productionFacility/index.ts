import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProductionFacilityVO, ProductionFacilityForm, ProductionFacilityQuery } from '@/api/base/productionFacility/types';

/**
 * 查询生产装置列表
 * @param query
 * @returns {*}
 */

export const listProductionFacility = (query?: ProductionFacilityQuery): AxiosPromise<ProductionFacilityVO[]> => {
  return request({
    url: '/base/productionFacility/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询生产装置列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllProductionFacility = (query?: ProductionFacilityQuery): AxiosPromise<ProductionFacilityVO[]> => {
  return request({
    url: '/base/productionFacility/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询生产装置详细
 * @param id
 */
export const getProductionFacility = (id: string | number): AxiosPromise<ProductionFacilityVO> => {
  return request({
    url: '/base/productionFacility/' + id,
    method: 'get'
  });
};

/**
 * 新增生产装置
 * @param data
 */
export const addProductionFacility = (data: ProductionFacilityForm) => {
  return request({
    url: '/base/productionFacility',
    method: 'post',
    data: data
  });
};

/**
 * 修改生产装置
 * @param data
 */
export const updateProductionFacility = (data: ProductionFacilityForm) => {
  return request({
    url: '/base/productionFacility',
    method: 'put',
    data: data
  });
};

/**
 * 删除生产装置
 * @param id
 */
export const delProductionFacility = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/productionFacility/' + id,
    method: 'delete'
  });
};
